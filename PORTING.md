# Porting checklist: Avee Player 1.2.252 → Vizee Player

The rule: every screen, bar, dialog and list row is rebuilt **from 1.2.252's own files**
(its layouts in `res/layout`, its settings in `res/xml/preferences.xml`, and its code,
translated). Anything that differs from 1.2 gets rebuilt the way 1.2 does it, not by eye.

Status:
- **1.2** = 1.2's layout/code ported
- **partial** = some of it is 1.2's, some is a rebuild
- **rebuilt** = made by eye, must be redone from 1.2's files
- **missing** = not in Vizee yet
- **skip** = Pro, ads, store or Avee's own branding (left out on purpose)

## 1. Main screen shell (`main_activity`, `MainActivity`, `CustomViewPager`)
| 1.2 piece | Vizee | Status |
|---|---|---|
| 3 swipe pages Library / Queue / Visualizer (`viewPager`, `fragment_0/1/2`) | `SwipePager` | partial (pages are ours inside) |
| One shared player bar (`media_control_view`: `media_controls`, `layout-land/media_controls`, `media_controls_narrow`, `PlaybackUiController`) with hidden / narrow / full modes | `MediaControls` | 1.2 |
| One shared top bar (`toolbar`) with per-page icons | separate bars per page | rebuilt |
| Status bar background per page (`viewStatusBarBg`) | `statusStrip` | rebuilt |
| Side menu (`nav_header`, `drawer_layout_switch`, `drawer_layout_switch_lock_orient`) | `AppDrawer` | rebuilt |
| Volume pop-up (`popup_media_controls_volume`, `Zf1`) | `VolumePopup` | 1.2 |
| Overflow pop-up (`popup_media_controls_overflow`, `s31`) | `OverflowPopup` | 1.2 |

## 2. Library page (`fragment_0`)
| 1.2 piece | Status |
|---|---|
| Path tab strip (`psts_tab`, `tabStripPath`) | 1.2 layout, strip logic rebuilt |
| Rows (`list_item`, `ls`): art tile (`E3.s`), two lines, duration, ⋮, 28/56/112dp | 1.2 (`list_item_square` grid view missing) |
| Song list header (`header_songs_item`: Play All, Enqueue All, Sort, View) | 1.2 (Sort dialog missing) |
| Library list (`Lr`): Everything … Folders, without More… → Icecast / SHOUTcast | 1.2 (radio directories left out on purpose) |
| Theme styles (`AppTheme`…`AppTheme9`, `containerFG`, `listItemBackground`, `mediaControls*`) | 1.2 |
| Section headers (`header_albums_item`, `header_artists_item`, `header_folder_item`, `header_genres_item`, `header_playlists_item`, `header_songs_item`, `header_songs_stations_item`, `header_plain_item`, `header_plain_gone_item`) | missing |
| Footers (`footer_item`) | 1.2 |
| Fast scroller (`vertical_recycler_fast_scroller_layout`, `section_indicator_with_title`, `section_item`) | missing |
| Sort dialog (`dialog_sort`) | missing |
| Song details (`dialog_song_details`) | missing |
| Playlists: choose / create / rename / scan (`dialog_choose_playlist`, `dialog_create_playlist`, `dialog_rename_playlist`, `dialog_scan_playlists`) | missing |
| Add link (`dialog_add_link`) | rebuilt |

## 3. Queue page (`fragment_1`)
| 1.2 piece | Status |
|---|---|
| Queue header and rows (`header_queue_item`, `list_item`) | 1.2 |
| Reorder tip (`dialog_tip_reorder`) | missing |

## 4. Visualizer page (`fragment_2`, `VisualizerController`)
| 1.2 piece | Status |
|---|---|
| Engine | partial (AveeCraft's port of 1.2.101, not 1.2.252) |
| Template chooser (`dialog_choose_vizstyle`, `_element`, `_element_last`) | partial (layouts 1.2, logic rebuilt) |
| Chooser tiles (`SoftwareRenderTarget` recipe + its audio clip) | partial (recipe 1.2, drawn by our engine) |
| Editor (`dialog_customize_vis*`, `custom_section`, `custom_simple_item`, `dialog_custom_vis_add_element`, `CustomizeVisDialog`, `pv`, `uv`, `vv`, `av`, `bv`, `cv`) | 1.2 (1.2.252's own classes in `app/src/main/java/com/daaw`; glue in `EditorHost`/`EditorController`; 4 methods jadx could not decompile rebuilt from the APK bytecode) |
| Colour picker (`color_edit`, `color_preview`, `color_selector`, `color_widget`) | rebuilt |
| Background suggestions (`bgreco_chooser_list`, `bgreco_list_item`) | missing |
| Export video (`dialog_export_vis`, `dialog_export_vis_progress`) | missing |
| `ImageElement.render` (template 10 blank) | missing |
| CustomShader element, video backgrounds | missing |

## 5. Dialogs
| 1.2 piece | Status |
|---|---|
| Equalizer (`dialog_equalizer`, `dialog_equalizer_bar`) | partial (presets and curves 1.2, dialog rebuilt) |
| Sleep timer (`dialog_sleep_timer`) | rebuilt (ours is a plain list) |
| Audio/subtitle tracks (`track_selection_dialog`) | missing |
| Pop-up message / bubble (`popup_dialog_view`, `view_bubble_message`) | missing |

## 6. Settings (`res/xml/preferences.xml`, 25 entries)
| 1.2 piece | Status |
|---|---|
| Settings as its own screen (`preference_toolbar`, `preferences_category`) | rebuilt (ours is inside Library) |
| Every entry in `preferences.xml`, same order and groups | rebuilt |
| Language picker (`language_preference_widget`) and 1.2's translations | missing |
| Licenses (`licenses_fragment`) | missing |

## 7. Start-up
| 1.2 piece | Status |
|---|---|
| Splash (`activity_splash`) | skip the cat (Avee branding); keep the timing and behaviour |

## Left out on purpose
Ads (`ad_container`, `ad_footer_280`, `admob_empty_layout`), store/Pro (`dialog_store`,
`dialog_store_not_available_ver`, `store_item`, `dialog_promo_code`, every `*_pr` layout),
"Get free Premium", Website/FAQ, Contact Us, Buy us a coffee, social links.

## Order of work
1. ~~Shared player bar~~ done
2. Shared top bar (1.2's `toolbar` + per-page menus)
3. Settings screen from `preferences.xml`
4. Library page: tab strip, rows, headers, footers, fast scroller, sort
5. Queue page rows and header/footer
## Editor port plan (next up)

Our current editor (`editor/VizEditor.kt`) uses 1.2's layouts, but its logic is mine, so it doesn't behave like 1.2's.
It will be replaced by 1.2.252's own editor classes, copied in as Java and changed only where they must be to compile:

| 1.2.252 class | role | lines |
|---|---|---|
| `CustomizeVisDialog` | the editor window (`dialog_customize_vis`) | 479 |
| `pv` (C7493pv) | left side: element tree, add / reset grids | 559 |
| `av` (C3290av) | element-tree adapter (`custom_simple_item`, `custom_section`) | 140 |
| `bv` / `cv` (C3569bv, C3847cv) | tree rows | 198 + 191 |
| `uv` (C8887uv) | right side: one row per property, each type's row + detail layout | 2393 |
| `vv` (AbstractC9173vv) | bar / curve / measure detail editors | 635 |
| `wv` (C9452wv) | group header (open / close) | 81 |
| `If1` (C1158If1) | built-in element list (AudioProvider, BlurEffect, ...) | 257 |
| `InfiniteSeekBar`, `MyColorPickerView`, `MyAlphaSlider`, `MyLightnessSlider` | 1.2's own controls | |

Helpers they call: `Bb1`, `fn`, `Rl0`, `yD`, `Uu`, `Ub0`, `uE0` and a few small interfaces (about 2,000 lines).

1.2.252 stores settings in `PropertyGroup` / `ElementProperties` (JSON-backed).
Our engine (1.2.101) uses `CustomPropertiesList`, which is the same JSON format under an older name.
The plan is to wrap our engine's JSON objects in 1.2.252's `PropertyGroup`, so the copied editor edits the live visualizer directly.

6. Editor logic translated from 1.2's 9 editor classes
7. Remaining dialogs (sleep timer, song details, playlists, tracks)
8. `ImageElement.render`, then CustomShader and video backgrounds
9. Export video

## Found while porting the editor

- 1.2's MainActivity does NOT rebuild the screen on rotation: its manifest has
  `configChanges="screenSize|screenLayout|orientation|keyboardHidden"` and `onConfigurationChanged` fires event `O0`,
  which each part listens to and re-lays itself out. Vizee currently rebuilds the screen instead, so after turning the phone
  the editor comes back in its wide layout and closes the open element (1.2 keeps it). To fix: port the `O0` listeners.
- Editor text is English only for now (1.2's translations not copied yet).
