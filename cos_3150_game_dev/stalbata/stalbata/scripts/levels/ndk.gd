extends Node2D

@export var camera_left := 0
@export var camera_top := 0
@export var camera_right := 3
@export var camera_bottom := 1080

@onready var camera: Camera2D = $Player/Camera2D
@onready var background: Sprite2D = $Background


func _ready():
	var rect := background.get_global_transform() * background.get_rect()

	camera.limit_left = int(rect.position.x)
	camera.limit_top = int(rect.position.y)
	camera.limit_right = int(rect.end.x)
	camera.limit_bottom = int(rect.end.y)
	camera.reset_smoothing()

# Called every frame. 'delta' is the elapsed time since the previous frame.
func _process(delta: float) -> void:
	pass
