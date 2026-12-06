extends Control

@onready var start_button: Button = $VBoxContainer/StartButton
@onready var quit_button: Button = $VBoxContainer/QuitButton


# Called when the node enters the scene tree for the first time.
func _ready() -> void:
	start_button.pressed.connect(_on_start)
	quit_button.pressed.connect(_on_quit)
	
	start_button.grab_focus()


func _on_start() -> void:
	start_button.disabled = true
	SceneManager.change_scene("intro", "September 9th, 2005")


func _on_quit() -> void:
	get_tree().quit()
