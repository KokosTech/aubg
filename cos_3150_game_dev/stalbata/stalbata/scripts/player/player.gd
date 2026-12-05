extends CharacterBody2D

@export var speed: float = 100.0
@export var jump_velocity: float = -220.0
@export var jump_strength: float = 1.2

@onready var sprite = $Sprite2D

var gravity: float = 600.0


func _physics_process(delta: float) -> void:	
	# Add the gravity.
	if not is_on_floor():
		velocity += get_gravity() * delta

	# Handle jump.
	if Input.is_action_just_pressed("jump") and is_on_floor():
		velocity.y = jump_velocity * jump_strength

	# Get the input direction and handle the movement/deceleration.
	# As good practice, you should replace UI actions with custom gameplay actions.
	var direction := Input.get_axis("move_right", "move_left")
		
	if direction:
		sprite.flip_h = direction > 0
		velocity.x = direction * jump_velocity
	else:
		velocity.x = move_toward(velocity.x, 0, speed)

	move_and_slide()
	
	
