extends Area2D

@export_file("*.tscn") var next_level: String
@export var next_level_text: String
@export var lines: Array[String] = []


@onready var prompt: Sprite2D = $Prompt
@onready var _prompt_y := prompt.position.y


var player_inside := false


func _ready():
	prompt.visible = false
	body_entered.connect(_on_body_entered)
	body_exited.connect(_on_body_exited)


func _process(_delta: float) -> void:
	if prompt.visible:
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
	while is_inside_tree() and Dialogue.is_dialogue_active:
		await get_tree().process_frame


func _unhandled_input(event):
	if player_inside and event.is_action_pressed("interact"):
		get_viewport().set_input_as_handled()
		
		var to_say := get_lines()
		if not to_say.is_empty():
			Dialogue.start_dialogue(to_say)
		
		await _wait_for_dialogue()
		if not is_inside_tree():
			return
		finish_level()


func finish_level():
	if next_level.is_empty():
		push_warning("No next level set on " + name)
		return
		
	SceneManager.change_scene(next_level, next_level_text)
