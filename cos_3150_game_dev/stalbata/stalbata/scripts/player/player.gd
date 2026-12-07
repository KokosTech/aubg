extends CharacterBody2D

class_name Player


@export var speed: float = 210.0
@export var jump_velocity: float = -220.0
@export var jump_strength: float = 1.2


@onready var sprite = $Sprite2D


var gravity: float = 600.0

const CLIMB_SPEED := 60.0
var climb_zones := 0
var climbing := false
var climb_speed_mult := 1.0

# to fix in-game jumping (youtube 4Vhcqh9S2LM)
const COYOTE_TIME := 0.10
var coyote_timer := 0.0

# yt comment - personally, i find Jump Buffers just as, if not more, useful than Coyote Timers. Jump Buffers are especially super useful for speedy games.
const JUMP_BUFFER_TIME := 0.12
var jump_buffer_timer := 0.0

var hiding_zones := 0

var can_move = true


func _physics_process(delta: float) -> void:	
	if not can_move:
		velocity.x = 0.0
		if not is_on_floor():
			velocity += get_gravity() * delta
		move_and_slide()
		return
		
		
	# Ladders, pipes, webs
	
	var vert := Input.get_axis("jump", "move_down")
	var sideways := Input.get_axis("move_right", "move_left")
	
	if climb_zones > 0 and not climbing and vert != 0.0 and sideways == 0.0:
		climbing = true
		
	if climbing and (climb_zones == 0 or sideways != 0.0):
		climbing = false
		if velocity.y < 0.0:
			velocity.y = jump_velocity * jump_strength * lerpf(1.0, minf(climb_speed_mult, 1.0), 0.5)
	
	if climbing:
		var v := vert * CLIMB_SPEED * climb_speed_mult
		
		if vert == 0.0 and climb_speed_mult < 1.0:
			v = 100.0 * climb_speed_mult
			
		velocity = Vector2(0.0, v)
		move_and_slide()
		
		return
	
	var web := minf(climb_speed_mult, 1.0) if climb_zones > 0 else 1.0   # 
	
	# Add Coyote
	
	if is_on_floor():
		coyote_timer = COYOTE_TIME
	else:
		coyote_timer -= delta
		
		
	# Add the gravity.

	if not is_on_floor():
		velocity += get_gravity() * delta * web
		
	if web < 1.0:
		velocity.y = minf(velocity.y, 100.0 * web)


	# Add jump buffer
	
	if Input.is_action_just_pressed("jump"):
		jump_buffer_timer = JUMP_BUFFER_TIME
	else:
		jump_buffer_timer -= delta

	# Handle jump.
	
	# short
	if Input.is_action_just_released("jump") and velocity.y < 0.0 and not climbing:
		velocity.y *= 0.5
		
	if jump_buffer_timer > 0.0 and coyote_timer > 0.0:
		velocity.y = jump_velocity * jump_strength
		coyote_timer = 0.0
		jump_buffer_timer = 0.0


	# Get the input direction and handle the movement/deceleration.
	# As good practice, you should replace UI actions with custom gameplay actions.
	
	var direction := Input.get_axis("move_left", "move_right")

	if direction:
		sprite.flip_h = direction < 0
		velocity.x = direction * speed * web
	else:
		velocity.x = move_toward(velocity.x, 0, speed * web)

	move_and_slide()
	
	
