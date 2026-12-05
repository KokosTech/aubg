extends Node2D

@export var camera_left := 0
@export var camera_top := 0
@export var camera_right := 3
@export var camera_bottom := 1080

@export var note_flag: Interactable    
@export var plate := "CB 4867 MH"
@export var next_title := "Parliament, 23:15"

@onready var camera: Camera2D = $Player/Camera2D
@onready var background: Sprite2D = $Background

const FLAG_TEXT := {
	"FlagPoleL": ["Our flag. Still here."],
	"FlagPoleR": ["Twelve stars. None of them are helping tonight."],
	"FlagPoleC": ["Someone has left a note here - CB 4867 MH"]
}

func _wait_for_dialogue() -> void:
	await get_tree().process_frame
	while Dialogue.is_dialogue_active:
		await get_tree().process_frame
		
func _on_plain_flag(flag_name: String) -> void:
	var lines: Array[String] = []
	lines.assign(FLAG_TEXT[flag_name])
	Dialogue.start_dialogue(lines)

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
		flag.interacted.connect(_on_plain_flag.bind(flag_name))
	
# Called every frame. 'delta' is the elapsed time since the previous frame.
func _process(delta: float) -> void:
	pass
