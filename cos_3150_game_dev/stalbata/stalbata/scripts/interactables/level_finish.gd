extends Area2D

@export_file("*.tscn") var next_level: String
@export var next_level_text: String
@export var lines: Array[String] = []

var player_inside := false

@onready var prompt: Sprite2D = $Prompt
@onready var _prompt_y := prompt.position.y


func _ready():
	prompt.visible = false
	body_entered.connect(_on_body_entered)
	body_exited.connect(_on_body_exited)

func _process(_delta: float) -> void:
	if prompt.visible:   # gentle bob, snapped to whole pixels
		prompt.position.y = _prompt_y + roundf(sin(Time.get_ticks_msec() / 200.0))


func get_lines() -> Array[String]:
	return lines 

func _on_body_entered(body: Node2D):
	if body.is_in_group("Player"):
		player_inside = true
		prompt.visible = true

func _on_body_exited(body: Node2D):
	if body.is_in_group("Player"):
		player_inside = false
		prompt.visible = false
		
func _wait_for_dialogue() -> void:
	await get_tree().process_frame
	while Dialogue.is_dialogue_active:
		await get_tree().process_frame

func _unhandled_input(event):
	if player_inside and event.is_action_pressed("interact"):
		get_viewport().set_input_as_handled()
		
		var to_say := get_lines()
		if not to_say.is_empty():
			print("something to say")
			Dialogue.start_dialogue(to_say)
		
		print("AAAA")
		await _wait_for_dialogue()
		print("BBBBB")
		finish_level()


func finish_level():
	if next_level.is_empty():
		push_warning("No next level set on " + name)
		return
	SceneManager.change_scene(next_level, next_level_text)
