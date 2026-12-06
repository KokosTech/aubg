@tool
extends Node2D

@export var max_exposure := 0.05
var exposure := 0.0
var _done := false

@onready var tint: ColorRect = $HUD/RedTint
@onready var camera: Camera2D = $Player/Camera2D
@onready var background: Sprite2D = $Background

# Called when the node enters the scene tree for the first time.
func _ready() -> void:
	var rect := background.get_global_transform() * background.get_rect()

	camera.limit_left = int(rect.position.x)
	camera.limit_top = int(rect.position.y)
	camera.limit_right = int(rect.end.x)
	camera.limit_bottom = int(rect.end.y)
	camera.reset_smoothing()


func _process(delta: float) -> void:
	pass


func _physics_process(delta: float) -> void:
	if _done:
		return
	var seen := false
	for cam in get_tree().get_nodes_in_group("cameras"):
		if cam.sees_player:
			seen = true
			break
	exposure = exposure + delta if seen else maxf(0.0, exposure - delta * 0.5)
	tint.color.a = exposure / max_exposure * 0.35
	if exposure >= max_exposure:
		_done = true
		for p in get_tree().get_nodes_in_group("player"):
			p.set_physics_process(false)
		SceneManager.reset_level()
