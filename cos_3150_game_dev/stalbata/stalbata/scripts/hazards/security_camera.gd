@tool

extends Node2D

class_name SecurityCamera


@export var base_angle_deg := 90.0
@export var sweep_deg := 30.0
@export var sweep_speed := 0.8
@export var fov_deg := 35.0
@export var view_range := 150.0
@export var phase := 0.0
@export var idle_color := Color(1, 1, 0.3, 0.25)
@export var alert_color := Color(1, 0.15, 0.15, 0.4)


@onready var cone: Polygon2D = $Cone


var sees_player := false
var _clock := 0.0
var _player: Player


func _ready() -> void:
	add_to_group("cameras")
	if Engine.is_editor_hint():
		return
	_player = get_tree().get_first_node_in_group("Player") as Player
	_clock = phase


func _physics_process(delta: float) -> void:
	_clock += delta
	var facing := deg_to_rad(base_angle_deg + sin(_clock * sweep_speed) * sweep_deg)
	_draw_cone(facing)
	if Engine.is_editor_hint():
		return
	sees_player = _can_see(facing)
	cone.color = alert_color if sees_player else idle_color


func _draw_cone(facing: float) -> void:
	var half := deg_to_rad(fov_deg) / 2.0
	var pts := PackedVector2Array([Vector2.ZERO])
	for i in 9:
		var a := facing - half + 2.0 * half * i / 8.0
		pts.append(Vector2.from_angle(a) * view_range)
	cone.polygon = pts


func _can_see(facing: float) -> bool:
	if _player == null or _player.hiding_zones > 0:
		return false
	var to_player := _player.global_position - global_position
	if to_player.length() > view_range:
		return false
	return absf(angle_difference(facing, to_player.angle())) <= deg_to_rad(fov_deg) / 2.0
