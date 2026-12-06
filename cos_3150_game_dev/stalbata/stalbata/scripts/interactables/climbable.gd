@tool
extends Area2D
class_name Climbable

@export var texture: Texture2D:        # one tile of the ladder/pipe/rope, repeats downward
	set(v):
		texture = v
		if is_node_ready():
			_apply()
@export var length := 64.0:            # how far down it goes, in pixels
	set(v):
		length = v
		if is_node_ready():
			_apply()
@export var hitbox_width := 8.0:
	set(v):
		hitbox_width = v
		if is_node_ready():
			_apply()

@onready var sprite: Sprite2D = $Sprite
@onready var shape_node: CollisionShape2D = $CollisionShape2D

func _ready() -> void:
	_apply()
	if Engine.is_editor_hint():
		return
	body_entered.connect(_on_enter)
	body_exited.connect(_on_exit)
func _on_enter(body: Node2D) -> void:
	if body.is_in_group("Player"):
		body.climb_zones += 1

func _on_exit(body: Node2D) -> void:
	if body.is_in_group("Player"):
		body.climb_zones -= 1

# The node's origin is the TOP CENTER; the climbable extends downward from it.
func _apply() -> void:
	var rect := RectangleShape2D.new()
	rect.size = Vector2(hitbox_width, length)
	shape_node.shape = rect
	shape_node.position = Vector2(0, length / 2.0)
	if texture == null:
		sprite.texture = null
		return
	var w := texture.get_size().x
	sprite.texture = texture
	sprite.texture_repeat = CanvasItem.TEXTURE_REPEAT_ENABLED   # makes it tile
	sprite.centered = false
	sprite.region_enabled = true
	sprite.region_rect = Rect2(0, 0, w, length)
	sprite.offset = Vector2(-w / 2.0, 0)
