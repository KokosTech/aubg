extends Node2D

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
