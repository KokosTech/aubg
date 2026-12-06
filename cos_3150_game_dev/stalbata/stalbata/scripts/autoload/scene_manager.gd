extends CanvasLayer

const SCENES := {
	"title": "res://scenes/ui/title.tscn",
	"intro": "res://scenes/intro.tscn",
	#"ndk_subway": "res://scenes/levels/level00_ndk/subway.tscn",
	"ndk": "res://scenes/levels/level00_ndk/ndk.tscn",
	"parliament_front": "res://scenes/levels/level01_parliament_exterior/parliament_intro.tscn",
	"parliament_wall": "res://scenes/levels/level01_parliament_exterior/parliament_pk.tscn",
	"parliament_vents": "res://scenes/levels/level02_parliament_vent/parliament_vent.tscn",
	"parliament_vents_end": "res://scenes/levels/level02_parliament_vent/parliament_vent_end.tscn",
	"parliament_basement": "res://scenes/levels/level03_parliament_basement/parliament_basement.tscn",
	"parliament_basement_end": "res://scenes/levels/level03_parliament_basement/parliament_end_cutscene.tscn",
	"to_be_continued": "res://scenes/ui/to_be_continued.tscn",
}


@onready var fade: ColorRect = $Fade
@onready var title: Label = $Title


var busy := false

func _ready() -> void:
	fade.modulate.a = 0.0
	title.visible = false

func change_scene(path: String, title_text := "") -> void:
	if busy:
		return
	busy = true
	await create_tween().tween_property(fade, "modulate:a", 1.0, 0.4).finished
	if title_text != "":
		title.text = title_text
		title.visible = true
		await get_tree().create_timer(1.5).timeout
		title.visible = false
	if path.begins_with("uid://") or path.ends_with("*tscm") or path.begins_with("res://"):
		get_tree().change_scene_to_file(path)
	else:
		get_tree().change_scene_to_file(SCENES[path])
	await get_tree().process_frame
	await get_tree().process_frame
	await create_tween().tween_property(fade, "modulate:a", 0.0, 0.4).finished
	busy = false

func reset_level() -> void:
	change_scene(get_tree().current_scene.scene_file_path)
