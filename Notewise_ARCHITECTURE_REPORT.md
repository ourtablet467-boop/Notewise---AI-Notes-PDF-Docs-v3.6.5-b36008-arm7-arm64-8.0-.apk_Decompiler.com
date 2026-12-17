# Notewise Decompiled Architecture Report Card

## Scope and confidence

This report is based on the decompiler workspace (`resources/res`, `resources/assets`, and `sources`). The export contains no `lib/` directory or `.so` files; native entry points and Java wrappers are visible, but their native algorithms are not. Several app implementations referenced by layout XML are missing from the source export or are obfuscated. Numeric implementation details below are limited to what can be verified.

## 1. Fountain pen, ballpoint, calligraphy, and creative-brush rendering

### Rendering resources

- `resources/res/raw/pen_circle_capsule_vertex.glsl` passes quad position and stroke endpoint/radius/feather parameters to the fragment shader.
- `resources/res/raw/pen_circle_capsule_fragment.glsl` evaluates an uneven-capsule signed-distance function for two circles of potentially different radii, connects them with common tangents, and applies `smoothstep(feather, -feather, distance)` for antialiasing. It emits premultiplied `u_color`.
- `resources/res/raw/pen_ellipse_capsule_vertex.glsl` passes endpoint ellipse widths, feather, X:Y ratio, and four tangent points.
- `resources/res/raw/pen_ellipse_capsule_fragment.glsl` unions two axis-aligned ellipse SDF approximations with a tangent quadrilateral; near-zero center separation falls back to the larger ellipse. `u_color` is premultiplied by the resulting alpha.
- `resources/res/raw/creative_brush_stamp_vertex.glsl` transforms each stamp via `u_mvp` and passes UVs and per-stamp parameters.
- `resources/res/raw/creative_brush_stamp_fragment.glsl` samples `u_tipTexture`, uses its red channel as tip intensity, multiplies by `v_stampParams.x` (pressure alpha), then composites premultiplied `u_color`.
- `resources/res/raw/overdraw_clear_vertex.glsl` transforms a position-only quad; `resources/res/raw/overdraw_clear_fragment.glsl` outputs the supplied `u_color`.

The texture resources are:

- `resources/res/drawable/creative_brush_tip_bamboo.png`
- `resources/res/drawable/creative_brush_tip_cross.png`
- `resources/res/drawable/creative_brush_tip_detail.png`
- `resources/res/drawable/creative_brush_tip_dots.png`
- `resources/res/drawable/creative_brush_tip_leaves.png`
- `resources/res/drawable/creative_brush_tip_plastic.png`
- `resources/res/drawable/creative_brush_tip_scratches.png`
- `resources/res/drawable/creative_brush_tip_spill.png`
- `resources/res/drawable/creative_brush_tip_stain.png`
- `resources/res/drawable/creative_brush_tip_wet.png`

### Brush preset evidence

`sources/dv/a.java` is the decompiled creative-brush preset table. Its `a(cy.u6)` switch maps Oil, Spill, Watercolor, Comics, Scratches, Dots, Leaves, Cross, and Glow enums to corresponding presets/tips; Unknown/Pencil/Unrecognized map to Detail. Presets are initialized with ten floating-point parameters and a texture resource ID. Because the decompiled fields and constructor arguments are unnamed, their individual meanings (nib angle, taper, spacing, pressure curve, etc.) cannot be safely assigned from this file alone.

The shaders establish `u_color`, `u_tipTexture`, and `v_stampParams`; the export does not reveal the Java/Kotlin GL program binder or `u_nibAngle`/taper/pressure-curve uniform bindings. Thus the shaders demonstrate rendering math, not the full fountain/ballpoint/calligraphy parameter pipeline.

## 2. Stroke physics, stabilization, and trajectory prediction

- `sources/com/yygg/note/app/jni/smoothmotion/SmoothMotionJNI.java` declares `createInkStrokeModeler`, `destroyInkStrokeModeler`, `init`, `resetInkStrokeModeler`, `smoothMotionDown`, `smoothMotionMove`, `smoothMotionUp`, and `predictMotionMove`; all operations are native and load `smooth_motion`.
- `sources/com/yygg/note/app/note/sketchengine/motion/data/SimpleMotionData.java` is the returned point record: `x()`, `y()`, `pressure()`, `timeMs()`.
- `sources/com/vivo/trackpredictor/core/TrackPredCore.java` loads native `track_prediction`, initializes with two config files, and exposes `doPredict` overloads. For tool-type values 1 or 2 it forwards each point’s time, coordinates, Android action code, pressure, and tool type to native `predict`; other tool types return the latest supplied coordinates unmodified.
- `sources/com/vivo/penengine/impl/VivoAlgorithmManagerImpl.java` gates that predictor on a Vivo-branded tablet. `computeEstimatePoint(MotionEvent)` includes historical samples (stylus history handling differs from other tools), appends the current point, and calls `TrackPredCore`. It also binds `com.vivo.penalgoengine` for shape detection.
- Predictor assets: `resources/assets/optparam1130.cfg`, `resources/assets/optparam1130_best.cfg`, `resources/assets/optparam240_12.cfg`, `resources/assets/optparam240_30_721_best2.cfg`, and `resources/assets/predict/estimate.hdb`. `TrackPredCore.init` copies `optparam1130_best.cfg` and `optparam240_12.cfg` to cache and passes those paths to native initialization.

The `Down`/`Move`/`Up` Java API contract is visible by method names and arguments; smoothing, interpolation, buffering, and prediction internals are not included. No recoverable `smooth_curve_modeler*` source was found. The requested `pen_stroke_max_standard_deviation_threshold*` and `stroke_long_hold_move_buffer` values are shape/hold-to-draw gesture resources (category 5), not evidence of a universal motion stabilizer constant. No palm-rejection algorithm or default velocity/stabilization constants can be verified.

## 3. Smart lasso selection and object manipulation

- `resources/res/layout/fragment_lasso_details.xml` exposes Freeform and Rectangle modes, “select locked objects”, screenshot, “Full selection only”, and a block-type selector (`BlockTypeSelectionFragment`). This establishes configuration/UI options, not the hit-test algorithm.
- `resources/res/layout/popup_block_selection_more_menu.xml` exposes horizontal/vertical flip, z-order front/back, aspect-ratio lock, copy/cut, lock, group/ungroup, create link, add to library, and screenshot actions.
- Related layouts: `resources/res/layout/view_selection_control_button.xml`, `resources/res/layout/view_selection_control_crop_operation.xml`, `resources/res/layout/view_selection_control_lasso_operation.xml`, `resources/res/layout/view_selection_control_mode_operation.xml`, `resources/res/layout/view_selection_control_more_operation.xml`, `resources/res/layout/view_selection_control_shape_operation.xml`, `resources/res/layout/view_selection_control_table_operation.xml`, and `resources/res/layout/view_selection_control_tool_operation.xml`.
- OCR UI: `resources/res/layout/fragment_ai_insight_dialog.xml` includes a selection-language button, OCR result text, AI Insight panel, and convert/replace/copy actions. `sources/com/miui/penengine/ocr/MiuiInk.java` and `MiuiRecognize.java` are platform OCR integration classes; `sources/com/yygg/note/app/firebase/data/RemoteConfigOcrConfig.java` indicates remote OCR configuration.

The XML proves the available selection modes and actions. Freeform/rectangle intersection policy, locked-object selection behavior, grouping mechanics, screenshot capture pipeline, and handwriting-to-text conversion flow are not traceable end-to-end from the available named source.

## 4. Premium page templates and custom page sizing

The built-in template names in `resources/res/values/strings.xml` are **Blank, Rule, Grid, Dot, Cornell A, Cornell B, Engineering Grid, Hexagonal Grid, Legal, Music Score, Guitar Score, and Guitar Tablature**. The strings name these templates but do not encode their line spacing, ratios, colors, or drawing geometry.

- `resources/res/layout/fragment_page_template_dialog.xml` hosts `com.yygg.note.app.note.template.TemplateBodyView`, a built-in/custom selector, page-size view, and apply-current-page action.
- `resources/res/layout/fragment_built_in_template.xml` provides category/template UI; `resources/res/layout/fragment_custom_template.xml` provides custom-template sorting and a recycler.
- `resources/res/layout/view_page_size.xml` exposes width and height inputs, preset selection, aspect-ratio lock, and width/height exchange.
- `resources/res/layout/popup_custom_template_import.xml` and strings `import_custom_template_invalid_page_size` / `import_custom_template_too_many_pages_message` show import validation. The error says pages in one template must share a size and each side must fall within runtime-supplied minimum/maximum bounds; numeric limits are not in the string.
- Template UI strings warn when template and page aspect ratios differ and offer to update page size to fit.
- `resources/res/layout/fragment_built_in_template.xml` sets density and line-width sliders to default **5** on a **1–10** integer scale.
- `resources/res/layout/view_template_body.xml` contains a fragment host. `view_page_size.xml` shows a preview capped by `template_page_preview_max_size`; the preview’s `1.4` ratio is a UI constraint, not verified template/page geometry.

Although the layout references `TemplateBodyView`, its implementation is not present as a named source file in this export. Exact template geometry, spacing ratios, ink colors, rendering code, custom-template aspect-fit math, and numeric import bounds cannot be substantiated. They should not be inferred from thumbnails or preview layout.

## 5. Hold-to-draw shapes, straight lines, and precision rulers

### Thresholds and shape controls

- `resources/res/values/dimens.xml`: `pen_stroke_max_standard_deviation_threshold_on_straight_line_detection` = **12dp**; `highlighter_stroke_max_standard_deviation_threshold_on_straight_line_detection` = **16dp**; `tape_stroke_max_standard_deviation_threshold_on_straight_line_detection` = **16dp**; `stroke_long_hold_move_buffer` = **4dp**.
- `resources/res/layout/fragment_shape_details.xml` provides selectable shape pages, line type, coordinate axes (default shown as 2), line heads, optional 3D lines, origin-position slider (0–100), point count (3–72), border width (1–100), corner radius (0–100), border color, and fill color.
- `resources/res/layout/fragment_pen_details.xml` and `resources/res/layout/fragment_creative_brush_details.xml` expose a hold-to-draw toggle. `sources/com/vivo/penengine/impl/VivoAlgorithmManagerImpl.java` delegates shape recognition to a bound Vivo service with shape mode `1`; this is device-gated.

The standard-deviation values are spatial thresholds in dp. They do not reveal a time-to-hold threshold or the classification implementation. `sources/com/yygg/note/app/ml/tensorflow/TensorflowShapeRecognizer$TensorflowShapeRecognizerException.java` is present, but not the recognizer implementation.

### Ruler rendering

- `resources/res/layout/view_straight_edge_ruler.xml`, `resources/res/layout/view_protractor_ruler.xml`, and `resources/res/layout/view_triangle_ruler.xml` attach the matching body views and an angle-indicator view.
- `sources/com/yygg/note/app/note/toolbox/ruler/StraightEdgeRulerBodyView.java` draws the ruler face and mirrored graduated scales. `onDraw` uses ruler state for spacing, units, labels, and graduation sizes; shared scale drawing is delegated to `bw.i.a`.
- `sources/com/yygg/note/app/note/toolbox/ruler/ProtractorRulerBodyView.java` draws a circular or semicircular protractor. It iterates marks by 1 degree, uses stronger marks every 5 degrees and labels every 10 degrees; 360-degree mode has 360 marks, while 180-degree mode uses 181.
- `sources/com/yygg/note/app/note/toolbox/ruler/TriangleRulerBodyView.java` draws a triangle via Canvas vertices and transforms three graduated edges using per-edge ruler state.
- `resources/res/values/dimens.xml`: straight-edge height **120dp**; triangle min/default/max **150/250/450dp**; protractor min/default/max radius **150/250/450dp**; large/small graduation heights **30/15dp**; ruler motion-correction buffer **30dp**.

Drawing is observed; interaction/snapping math is not fully exposed in these body views. The precise angle/line snapping controller is outside the named view classes or absent from the source dump.

## 6. Study Tape, scribble-to-erase, and smart eraser

- `resources/res/layout/fragment_tape_details.xml` exposes hold-to-draw, a pattern picker, stroke width slider **10–100**, and color controls.
- `resources/res/layout/popup_tape_pattern_type.xml` contains Plain, Dot, Line, and Grid pattern buttons; `resources/res/layout/view_tape_pattern_button.xml` supplies their button layout.
- `resources/res/values/strings.xml` includes the “hide all tapes on the current page” message. A corresponding reveal-all action/algorithm was not located.
- `resources/res/layout/fragment_pen_details.xml` and `resources/res/layout/fragment_creative_brush_details.xml` expose “Scribble to erase” toggles. `sources/com/yygg/note/app/R.java` declares a `scribble_to_erase` raw resource ID, but the corresponding file is not present in the export; the gesture classifier and erase dispatch are not recoverable here.
- `resources/res/layout/fragment_eraser_details.xml` exposes an “erase entire object” mode switch, locked-object erasing switch, auto-deselect, block-type selection, eraser size **10–100**, and clear-page action.

The controls distinguish a whole-object mode from other erasing behavior, but the source dump does not establish exact pixel-vs-object processing, scribble recognition thresholds, tape reveal-state handling, or gesture-to-object deletion flow. The known straight-line deviation threshold for tape is **16dp** (category 5); do not conflate it with scribble detection.

## 7. Audio recording, stroke activity sync, and AI

### Audio

- `resources/res/layout/fragment_audio_recording_details.xml` provides recording selection/list, play/pause, ±10-second controls, speed selection, playback slider, current/remaining time, and `AudioBreakpointIndicatorView`.
- `sources/com/yygg/note/app/note/toolbox/tooldetails/audio/AudioBreakpointIndicatorView.java` draws a dot at each cumulative segment boundary: it sums `List<Long>` durations, maps each prefix sum onto seekbar width, and uses `audio_seekbar_breakpoint_indicator_radius` (**2dp**) as the dot radius. It draws no dots for one or fewer segment values or nonpositive total duration.

This links recording-segment durations to playback positions. It does not by itself prove stroke-to-audio timestamp synchronization, bookmark creation, or timeline persistence; those data/controller sources are not exposed in the inspected files.

### AI feature surfaces

- **Magic Select:** `resources/res/layout/fragment_ai_magic_select.xml` hosts `com.yygg.note.app.note.ai.magicselect.AIMagicSelectView`, a detecting state/sparkle animation, progress text, and close action.
- **AI Insight / handwriting OCR:** `resources/res/layout/fragment_ai_insight_dialog.xml` displays selectable OCR text, insight preview/full-text panels, processing shimmer, language selection, and convert/replace/copy controls.
- **Guided Podcast:** `resources/res/layout/view_chatbot_podcast_playback.xml` is a podcast playback surface; `resources/res/layout/fragment_ai_chat.xml` contains the chatbot surface.
- **AI Quiz:** UI components are in `resources/res/layout/view_ai_quiz_error.xml`, `resources/res/layout/view_ai_quiz_loading.xml`, `resources/res/layout/view_ai_quiz_option.xml`, `resources/res/layout/view_ai_quiz_question.xml`, and `resources/res/layout/view_ai_quiz_summary.xml`.
- AI DTO package files include `sources/com/yygg/note/app/api/dto/ai/k.java` and `l.java`; their obfuscated class names do not establish feature-specific request/response semantics.

The resource hierarchy confirms feature surfaces and some local display states, but does not reveal model hosting, prompt construction, network endpoints, server-side processing, or data retention. It is not possible to claim that each AI feature uses a particular model or shares one backend.

## Architecture takeaways for a Compose implementation

1. Keep input collection (stylus history), smoothing, prediction, and stroke persistence as separate interfaces. Treat device-vendor prediction as an optional adapter with a deterministic fallback.
2. Model brush properties explicitly (tip texture, spacing, angle behavior, pressure-to-width/alpha curve, taper) rather than copying the decompiler’s unnamed preset tuple fields.
3. Keep the rendering core platform-independent: stream stroke segments to a renderer, using capsule distance fields for smooth variable-width strokes and textured stamp quads for creative brushes.
4. Represent selection as a typed operation over objects and use explicit intersection/full-containment policy; selection UI switches alone are not the selection algorithm.
5. Define page templates as declarative geometry in normalized page coordinates, with exact sizing and color specs owned by data rather than guessed from thumbnails.
6. Make rulers pure geometry/state models whose drawing and snapping share transforms; keep snap tolerances and hold thresholds as separately testable settings.
7. Store audio segments and any stroke/bookmark timestamps in one monotonic media-time domain. For AI, isolate OCR, selection, insight, quiz, and audio-summary workflows behind explicit service interfaces and consent/data-lifecycle boundaries.
