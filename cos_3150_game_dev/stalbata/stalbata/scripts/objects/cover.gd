extends Area2D

func _ready() -> void:
	collision_layer = 0
	collision_mask = 0
	set_collision_mask_value(2, true)
	body_entered.connect(_on_enter)
	body_exited.connect(_on_exit)

func _on_enter(body: Node2D) -> void:
	if body is Player:
		body.hiding_zones += 1
		body.sprite.modulate.a = 0.55

func _on_exit(body: Node2D) -> void:
	if body is Player:
		body.hiding_zones -= 1
		if body.hiding_zones == 0:
			body.sprite.modulate.a = 1.0
