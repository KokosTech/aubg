extends Area2D

@export var off_time := 2.0
@export var warmup := 0.5
@export var on_time := 1.5
@export var cooldown := 0.3
@export var start_delay := 0.0
@export var hot_color := Color(1.0, 0.25, 0.2)

@onready var sprite: AnimatedSprite2D = $Sprite2D
var deadly := false

func _ready() -> void:
	collision_layer = 0
	collision_mask = 0
	set_collision_layer_value(4, true)
	set_collision_mask_value(2, true)
	get_tree().create_timer(start_delay).timeout.connect(_start_cycle)

func _start_cycle() -> void:
	var tw := create_tween().set_loops()
	tw.tween_interval(off_time)
	tw.tween_property(sprite, "modulate", hot_color, warmup)
	tw.tween_callback(_set_deadly.bind(true))
	tw.tween_interval(on_time)
	tw.tween_callback(_set_deadly.bind(false))
	tw.tween_property(sprite, "modulate", Color.WHITE, cooldown)

func _set_deadly(value: bool) -> void:
	deadly = value

func _physics_process(_delta: float) -> void:
	if not deadly:
		return

	for body in get_overlapping_bodies():
		if body is Player:
			deadly = false
			body.set_physics_process(false)
			SceneManager.reset_level()
