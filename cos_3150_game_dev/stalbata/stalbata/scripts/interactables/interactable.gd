@tool

extends Area2D
class_name Interactable

signal interacted
@export var one_shot := false
@export var lines: Array[String] = []

var _player_in := false
@onready var prompt: Sprite2D = $Prompt
@onready var _prompt_y := prompt.position.y


func _ready() -> void:
	prompt.visible = false
	body_entered.connect(_on_enter)
	body_exited.connect(_on_exit)


func disable() -> void:
	_player_in = false
	prompt.visible = false
	set_deferred("monitoring", false)
	
	
func get_lines() -> Array[String]:
	return lines 
	
	
func force_trigger():
	var to_say := get_lines()
	if not to_say.is_empty():
		Dialogue.start_dialogue(to_say)


func _on_enter(body: Node2D) -> void:
	if body.is_in_group("Player"):
		_player_in = true
		prompt.visible = true


func _on_exit(body: Node2D) -> void:
	if body.is_in_group("Player"):
		_player_in = false
		prompt.visible = false


func _process(_delta: float) -> void:
	if prompt.visible:
		prompt.position.y = _prompt_y + roundf(sin(Time.get_ticks_msec() / 200.0))


func _unhandled_input(event: InputEvent) -> void:
	if Engine.is_editor_hint():
		return
	if _player_in and event.is_action_pressed("interact") and not Dialogue.is_dialogue_active:
		get_viewport().set_input_as_handled()
		interacted.emit()
		var to_say := get_lines()
		if not to_say.is_empty():
			Dialogue.start_dialogue(to_say)
		if one_shot:
			disable()
