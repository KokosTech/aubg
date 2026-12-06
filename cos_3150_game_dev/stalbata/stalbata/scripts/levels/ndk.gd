extends Node2D

@export var camera_left := 0
@export var camera_top := 0
@export var camera_right := 3
@export var camera_bottom := 1080


@export var note_flag: Interactable    
@export var plate := "CB 4867 MH"
@export var next_title := "Parliament, 11:00"


@onready var camera: Camera2D = $Player/Camera2D
@onready var background: Sprite2D = $Background


const FLAG_TEXT := {
	"FlagPoleL": ["Our flag. Surprisingly. Still here."],
	"FlagPoleR": ["Hammer and Sickle. Would've been useful if I were a farmer."],
	"FlagPoleC": ["Someone has left a note here - CB 4867 MH"]
}


const TAXI_LINES: Array[String] = [
	"Driver: Deeba, be quiet. What took you so long?",
	"Driver: Were you followed? Are you sure?",
	"Driver: Hop right it, I've already got the meter up and running!",
	"Driver: FYI - There's a vent near the roof. Good luck, Pattinson.",
]


func _wait_for_dialogue() -> void:
	await get_tree().process_frame
	while Dialogue.is_dialogue_active:
		await get_tree().process_frame
		
		
func _on_plain_flag(flag_name: String) -> void:
	var lines: Array[String] = []
	lines.assign(FLAG_TEXT[flag_name])
	Dialogue.start_dialogue(lines)
	
	
func _on_note_flag(flag_name: String) -> void:
	_on_plain_flag(flag_name)
	await _wait_for_dialogue()
	GameState.has_note = true
	
	
func _on_taxi(taxi) -> void:
	if not taxi.is_contact or not GameState.has_note:
		return
	Dialogue.start_dialogue(TAXI_LINES)
	await _wait_for_dialogue()
	taxi.disable()

	for p in get_tree().get_nodes_in_group("player"):
		p.can_move = false
	SceneManager.change_scene("parliament_front", next_title)


func _ready():
	var rect := background.get_global_transform() * background.get_rect()

	camera.limit_left = int(rect.position.x)
	camera.limit_top = int(rect.position.y)
	camera.limit_right = int(rect.end.x)
	camera.limit_bottom = int(rect.end.y)
	camera.reset_smoothing()
	
	for flag_name in FLAG_TEXT:
		var flag: Interactable = $Environment.get_node_or_null(flag_name)
		
		if flag == null:
			continue
		elif flag == note_flag:
			flag.interacted.connect(_on_note_flag.bind(flag_name))
			continue
		
		flag.interacted.connect(_on_plain_flag.bind(flag_name))
		
	for taxi in get_tree().get_nodes_in_group("taxis"):
		taxi.interacted.connect(_on_taxi.bind(taxi))
	
