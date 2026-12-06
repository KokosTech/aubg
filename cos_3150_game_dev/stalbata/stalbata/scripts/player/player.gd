extends CharacterBody2D

@export var speed: float = 100.0
@export var jump_velocity: float = -220.0
@export var jump_strength: float = 1.3

@onready var sprite = $Sprite2D

var gravity: float = 600.0

const CLIMB_SPEED := 60.0
var climb_zones := 0
var climbing := false


func _physics_process(delta: float) -> void:	
	# Ladders and pipes: W or S grabs, A or D lets go
	var vert := Input.get_axis("jump", "move_down")
	var sideways := Input.get_axis("move_right", "move_left")
	if climb_zones > 0 and not climbing and vert != 0.0 and sideways == 0.0:
		climbing = true
	if climbing and (climb_zones == 0 or sideways != 0.0):
		climbing = false
		if climb_zones == 0 and vert < 0.0:
			velocity.y = jump_velocity * jump_strength
	if climbing:
		velocity = Vector2(0.0, vert * CLIMB_SPEED)
		move_and_slide()
		return
	
	# Add the gravity.
	if not is_on_floor():
		velocity += get_gravity() * delta

	# Handle jump.
	if Input.is_action_just_released("jump") and velocity.y < 0.0 and not climbing:
		velocity.y *= 0.5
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
	
	
