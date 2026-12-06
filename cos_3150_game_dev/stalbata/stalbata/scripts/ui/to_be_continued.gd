extends Control

func _ready() -> void:
	$Label.modulate.a = 0.0
	create_tween().tween_property($Label, "modulate:a", 1.0, 1.5)
	await get_tree().create_timer(4.0).timeout
	_finish()

func _unhandled_input(event: InputEvent) -> void:
	if event.is_action_pressed("interact"):
		_finish()

func _finish() -> void:
	set_process_unhandled_input(false)
	SceneManager.change_scene("res://scenes/ui/title.tscn")
