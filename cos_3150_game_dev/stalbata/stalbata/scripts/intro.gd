extends Control

# Placeholder story text: rewrite it in your own words
const MESSAGES := [
	{"from": "Unknown", "text": "Don't call back. Just read."},
	{"from": "Unknown", "text": "What you want is in his old office. Top floor."},
	{"from": "Unknown", "text": "Get out at NDK. Check the flags. You'll know the car."},
	{"from": "Unknown", "text": "Tonight. Don't be late."},
]
const CHARS_PER_SEC := 24.0

@onready var from_label: Label = $Phone/Screen/From
@onready var text_label: Label = $Phone/Screen/Text
@onready var hint: Label = $Hint

var _i := -1
var _t := 0.0

func _ready() -> void:
	GameState.new_game()
	from_label.text = ""
	text_label.text = ""
	await get_tree().create_timer(1.0).timeout
	_next()

func _next() -> void:
	_i += 1
	if _i >= MESSAGES.size():
		set_process_unhandled_input(false)
		SceneManager.change_scene("ndk", "NDK metro, 22:47")
		return
	#beep.play()
	from_label.text = MESSAGES[_i]["from"]
	text_label.text = MESSAGES[_i]["text"]
	text_label.visible_characters = 0
	_t = 0.0

func _process(delta: float) -> void:
	if _i >= 0 and _t < text_label.text.length():
		_t += delta * CHARS_PER_SEC
		text_label.visible_characters = int(_t)
	hint.visible = _t >= text_label.text.length() and int(Time.get_ticks_msec() / 900) % 2 == 0

func _unhandled_input(event: InputEvent) -> void:
	if _i < 0 or not event.is_action_pressed("interact"):
		return
	if _t < text_label.text.length():
		_t = text_label.text.length()
		text_label.visible_characters = -1
	else:
		_next()
