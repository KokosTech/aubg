@tool
extends Area2D

@export var lift := 1400.0          # upward acceleration (your gravity is about 600)
@export var max_rise := 140.0       # top upward speed
@export var width := 32.0:
	set(v):
		width = v
		if is_node_ready():
			_apply()
@export var height := 96.0:         # how high the air column reaches
	set(v):
		height = v
		if is_node_ready():
			_apply()

@onready var shape_node: CollisionShape2D = $CollisionShape2D

var active := true
var _t := 0.0

# The node's origin is the bottom center: put it on top of the ground.
func _ready() -> void:
	collision_layer = 0
	collision_mask = 0
	set_collision_mask_value(2, true)
	_apply()

func _apply() -> void:
	var r := RectangleShape2D.new()
	r.size = Vector2(width, height)
	shape_node.shape = r
	shape_node.position = Vector2(0, -height / 2.0)

func _physics_process(delta: float) -> void:
	if Engine.is_editor_hint():
		return
	for body in get_overlapping_bodies():
		if body is Player:
			body.velocity.y = maxf(body.velocity.y - lift * delta, -max_rise)
