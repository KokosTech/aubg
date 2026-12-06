extends Node2D

@onready var player: Player = $Player
@onready var guard: Area2D = $StrangerDanger

@onready var camera: Camera2D = $Player/Camera2D
@onready var background: Sprite2D = $Background


var STRANGER_DIALOGUE: Array[String] = ["Stranger from NDK: Stop right there, criminal scum!"]
var NEXT_SCENE = "to_be_continued"


func _wait_for_dialogue() -> void:
	await get_tree().process_frame
	while Dialogue.is_dialogue_active:
		await get_tree().process_frame


func _ready() -> void:
	player.can_move = false

	var rect := background.get_global_transform() * background.get_rect()

	camera.limit_left = int(rect.position.x)
	camera.limit_top = int(rect.position.y)
	camera.limit_right = int(rect.end.x)
	camera.limit_bottom = int(rect.end.y)
	camera.reset_smoothing()
	
	await get_tree().create_timer(1.0).timeout
	var tw := create_tween()
	tw.tween_property(guard, "global_position:x", player.global_position.x + 40.0, 1.5)
	await tw.finished
	await get_tree().create_timer(0.4).timeout
	
	Dialogue.start_dialogue(STRANGER_DIALOGUE)
	await _wait_for_dialogue()
	SceneManager.change_scene(NEXT_SCENE, "")
