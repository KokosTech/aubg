@tool
extends Area2D
class_name Climbable

@export var texture: Texture2D:
	set(v):
		texture = v
		if is_node_ready():
			_apply()
			
@export var length := 64.0:
	set(v):
		length = v
		if is_node_ready():
			_apply()
			
@export var width := 0.0:
	set(v):
		width = v
		if is_node_ready():
			_apply()
			
@export var hitbox_width := 8.0:
	set(v):
		hitbox_width = v
		if is_node_ready():
			_apply()
			
			
@export var speed_multiplier: float = 1.0


@onready var sprite: Sprite2D = $Sprite
@onready var shape_node: CollisionShape2D = $CollisionShape2D


func _ready() -> void:
	_apply()
	if Engine.is_editor_hint():
		return
	body_entered.connect(_on_enter)
	body_exited.connect(_on_exit)
	
	
func _on_enter(body: Node2D) -> void:
	if body is Player:
		body.climb_zones += 1
		body.climb_speed_mult = speed_multiplier


func _on_exit(body: Node2D) -> void:
	if body is Player:
		body.climb_zones -= 1
		body.climb_speed_mult = 1.0


# The node's origin is the TOP CENTER; the climbable extends downward from it.
func _apply() -> void:
	var tex_w := texture.get_size().x if texture else 8.0
	var draw_w := width if width > 0.0 else tex_w
	var hit_w := hitbox_width if hitbox_width > 0.0 else draw_w

	var rect := RectangleShape2D.new()
	rect.size = Vector2(hit_w, length)
	shape_node.shape = rect
	shape_node.position = Vector2(0, length / 2.0)

	if texture == null:
		sprite.texture = null
		return
		
	sprite.texture = texture
	sprite.texture_repeat = CanvasItem.TEXTURE_REPEAT_ENABLED
	sprite.centered = false
	sprite.region_enabled = true
	sprite.region_rect = Rect2(0, 0, draw_w, length)
	sprite.offset = Vector2(-draw_w / 2.0, 0)
