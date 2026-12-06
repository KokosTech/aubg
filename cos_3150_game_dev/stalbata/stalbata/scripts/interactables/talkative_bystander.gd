@tool

extends Interactable


@export var char_texture: Texture2D:
	set(value):
		char_texture = value
		if is_node_ready():
			_apply_look()
@export var flip_h := false:
	set(value):
		flip_h = value
		if is_node_ready():
			_apply_look()


@onready var sprite: Sprite2D = $Sprite
@onready var shape_node: CollisionShape2D = $CollisionShape2D


func _ready() -> void:
	super._ready()
	_apply_look()


func _apply_look() -> void:
	if char_texture == null:
		sprite.texture = null
		return
	var size := char_texture.get_size()

	sprite.texture = char_texture
	sprite.centered = false
	sprite.offset = Vector2(-size.x / 2.0, -size.y)
	sprite.flip_h = flip_h

	var rect := RectangleShape2D.new()
	rect.size = Vector2(size.x + 16.0, size.y)
	shape_node.shape = rect
	shape_node.position = Vector2(0, -size.y / 2.0)

	if "centered" in prompt:
		prompt.centered = true
	#prompt.z_index = 10
	prompt.position = Vector2(0, -size.y - 5.0)
	_prompt_y = prompt.position.y  
