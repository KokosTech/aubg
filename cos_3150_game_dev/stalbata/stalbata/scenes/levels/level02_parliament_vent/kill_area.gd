extends Area2D


# Called when the node enters the scene tree for the first time.
func _ready() -> void:
	body_entered.connect(_on_body)

func _on_body(body: Node2D) -> void:
	print("AAAAADSKFndsjkfnskjdfs")
	if body is Player:
		body.set_physics_process(false)   # freeze the player during the fade
		SceneManager.reset_level()
