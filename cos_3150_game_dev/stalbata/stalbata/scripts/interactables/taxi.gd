@tool

extends Interactable

const WRONG_LINES: Array[String] = ["Driver: What are you talking about?"]


@export var plate := "CB 0000 XX":
	set(value):
		plate = value
		if is_node_ready():
			plate_label.text = plate
@export var is_contact := false

@onready var sprite: Sprite2D = $Sprite
@onready var shape_node: CollisionShape2D = $CollisionShape2D
@onready var plate_label: Label = $PlateLabel


func get_lines() -> Array[String]:
	if is_contact and GameState.has_note:
		return []
	return lines if not lines.is_empty() else WRONG_LINES


func _ready() -> void:
	super._ready()
	plate_label.text = plate
	if Engine.is_editor_hint():
		return
	add_to_group("taxis")
