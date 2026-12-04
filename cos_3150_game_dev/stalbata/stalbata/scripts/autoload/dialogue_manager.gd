extends CanvasLayer

const CHARS_PER_SECOND := 30.0

@onready var dialogue_box: Control = $DialogueBox
@onready var dialogue_text: Label = $DialogueBox/DialogueText

var dialogue_lines: Array[String] = []
var current_line_index: int = 0
var is_dialogue_active: bool = false
var typing_tween: Tween

func _ready() -> void:
	# keep input and typing working while the game is paused
	process_mode = Node.PROCESS_MODE_ALWAYS
	# stops words jumping between lines while typing
	dialogue_text.visible_characters_behavior = TextServer.VC_CHARS_AFTER_SHAPING
	dialogue_box.visible = false

	start_dialogue([
		"Freezing the game...",
		"And unfreezing it now!"
	])

func start_dialogue(lines: Array[String]):
	# pause game no moves
	get_tree().paused = true

	dialogue_lines = lines
	current_line_index = 0
	is_dialogue_active = true
	dialogue_box.visible = true
	show_line()

func show_line():
	dialogue_text.text = dialogue_lines[current_line_index]
	dialogue_text.visible_ratio = 0.0

	var duration := dialogue_text.text.length() / CHARS_PER_SECOND
	typing_tween = create_tween()
	typing_tween.tween_property(dialogue_text, "visible_ratio", 1.0, duration)

func _input(event):
	if not is_dialogue_active:
		return

	if event.is_action_pressed("interact"):
		get_viewport().set_input_as_handled()

		if typing_tween and typing_tween.is_running():
			# skip to the full line
			typing_tween.kill()
			dialogue_text.visible_ratio = 1.0
		else:
			advance_dialogue()

func advance_dialogue():
	current_line_index += 1

	if current_line_index < dialogue_lines.size():
		show_line()
	else:
		get_tree().paused = false
		is_dialogue_active = false
		dialogue_box.visible = false
