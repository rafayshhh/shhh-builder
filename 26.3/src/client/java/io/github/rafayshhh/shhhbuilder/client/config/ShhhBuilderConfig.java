package io.github.rafayshhh.shhhbuilder.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.github.rafayshhh.shhhbuilder.ShhhBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class ShhhBuilderConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final ShhhBuilderConfig INSTANCE = new ShhhBuilderConfig();

	private static Path getConfigPath() {
		try {
			if (FabricLoader.getInstance() != null && FabricLoader.getInstance().getConfigDir() != null) {
				return FabricLoader.getInstance().getConfigDir().resolve("shhh-builder.json");
			}
		} catch (Throwable ignored) {
		}
		return Path.of("config", "shhh-builder.json");
	}

	public enum HudPosition {
		TOP_LEFT("Top-Left"),
		TOP_RIGHT("Top-Right"),
		BOTTOM_LEFT("Bottom-Left"),
		BOTTOM_RIGHT("Bottom-Right");

		private final String displayName;

		HudPosition(String displayName) {
			this.displayName = displayName;
		}

		public String getDisplayName() {
			return displayName;
		}

		public HudPosition next() {
			HudPosition[] values = values();
			return values[(this.ordinal() + 1) % values.length];
		}
	}

	public enum HudScale {
		SMALL("Small (75%)", 0.75f),
		NORMAL("Normal (100%)", 1.0f),
		LARGE("Large (125%)", 1.25f);

		private final String displayName;
		private final float scale;

		HudScale(String displayName, float scale) {
			this.displayName = displayName;
			this.scale = scale;
		}

		public String getDisplayName() {
			return displayName;
		}

		public float getScale() {
			return scale;
		}

		public HudScale next() {
			HudScale[] values = values();
			return values[(this.ordinal() + 1) % values.length];
		}
	}

	public enum PreviewStyle {
		OUTLINES("Outlines"),
		TEXTURED("Textured");

		private final String displayName;

		PreviewStyle(String displayName) {
			this.displayName = displayName;
		}

		public String getDisplayName() {
			return displayName;
		}

		public PreviewStyle next() {
			PreviewStyle[] values = values();
			return values[(this.ordinal() + 1) % values.length];
		}
	}

	public enum BorderColor {
		BLOCK_COLOR("Block color"),
		WHITE("White"),
		BLACK("Black"),
		CYAN("Cyan");

		private final String displayName;

		BorderColor(String displayName) {
			this.displayName = displayName;
		}

		public String getDisplayName() {
			return displayName;
		}

		public BorderColor next() {
			BorderColor[] values = values();
			return values[(this.ordinal() + 1) % values.length];
		}
	}

	public enum QualityPreset {
		LOW("Low"),
		BALANCED("Balanced"),
		HIGH("High"),
		CUSTOM("Custom");

		private final String displayName;

		QualityPreset(String displayName) {
			this.displayName = displayName;
		}

		public String getDisplayName() {
			return displayName;
		}
	}

	public enum HudShowMode {
		MISSING_ONLY("Missing only"),
		ALL_ITEMS("Everything");

		private final String displayName;

		HudShowMode(String displayName) {
			this.displayName = displayName;
		}

		public String getDisplayName() {
			return displayName;
		}

		public HudShowMode next() {
			HudShowMode[] values = values();
			return values[(this.ordinal() + 1) % values.length];
		}
	}

	private boolean hudEnabled = true;
	private HudPosition hudPosition = HudPosition.TOP_LEFT;
	private HudScale hudScale = HudScale.NORMAL;
	private PreviewStyle previewStyle = PreviewStyle.TEXTURED;
	private int ghostRenderDistance = 48;
	private int ghostBlockLimit = 10_000; // 5000, 10000, 20000
	private int texturedBlockLimit = 2_000; // 1000, 2000, 3000, 6000
	private int texturedDistance = 24; // 16, 24, 32
	private int previewOpacity = 45; // 10% to 100%, step 5%
	private boolean texturedBorders = true;
	private BorderColor borderColor = BorderColor.BLOCK_COLOR;
	private int borderOpacity = 100; // 25% to 100%
	private boolean firstRunHelpShown = false;
	private boolean sampleHouseCopied = false;
	private boolean showKeyHints = true;
	private boolean autoCheckFromInventory = true;
	private boolean includeShulkerBoxes = true;
	private HudShowMode hudShowMode = HudShowMode.MISSING_ONLY;

	public static ShhhBuilderConfig getInstance() {
		return INSTANCE;
	}

	public boolean isHudEnabled() {
		return hudEnabled;
	}

	public void setHudEnabled(boolean hudEnabled) {
		this.hudEnabled = hudEnabled;
	}

	public int getGhostRenderDistance() {
		return ghostRenderDistance > 0 ? ghostRenderDistance : 48;
	}

	public void setGhostRenderDistance(int ghostRenderDistance) {
		this.ghostRenderDistance = ghostRenderDistance > 0 ? ghostRenderDistance : 48;
	}

	public void cycleGhostRenderDistance() {
		if (ghostRenderDistance <= 24) {
			ghostRenderDistance = 32;
		} else if (ghostRenderDistance <= 32) {
			ghostRenderDistance = 48;
		} else if (ghostRenderDistance <= 48) {
			ghostRenderDistance = 64;
		} else {
			ghostRenderDistance = 24;
		}
	}

	public int getGhostBlockLimit() {
		return (ghostBlockLimit == 5_000 || ghostBlockLimit == 10_000 || ghostBlockLimit == 20_000) ? ghostBlockLimit : 10_000;
	}

	public void setGhostBlockLimit(int ghostBlockLimit) {
		this.ghostBlockLimit = (ghostBlockLimit == 5_000 || ghostBlockLimit == 10_000 || ghostBlockLimit == 20_000) ? ghostBlockLimit : 10_000;
	}

	public void cycleGhostBlockLimit() {
		if (ghostBlockLimit <= 5_000) {
			ghostBlockLimit = 10_000;
		} else if (ghostBlockLimit <= 10_000) {
			ghostBlockLimit = 20_000;
		} else {
			ghostBlockLimit = 5_000;
		}
	}

	public PreviewStyle getPreviewStyle() {
		return previewStyle != null ? previewStyle : PreviewStyle.TEXTURED;
	}

	public void setPreviewStyle(PreviewStyle previewStyle) {
		this.previewStyle = previewStyle != null ? previewStyle : PreviewStyle.TEXTURED;
	}

	public void cyclePreviewStyle() {
		this.previewStyle = getPreviewStyle().next();
	}

	public int getTexturedBlockLimit() {
		return (texturedBlockLimit == 1_000 || texturedBlockLimit == 2_000 || texturedBlockLimit == 3_000 || texturedBlockLimit == 6_000) ? texturedBlockLimit : 2_000;
	}

	public void setTexturedBlockLimit(int texturedBlockLimit) {
		this.texturedBlockLimit = (texturedBlockLimit == 1_000 || texturedBlockLimit == 2_000 || texturedBlockLimit == 3_000 || texturedBlockLimit == 6_000) ? texturedBlockLimit : 2_000;
	}

	public void cycleTexturedBlockLimit() {
		if (texturedBlockLimit <= 1_000) {
			texturedBlockLimit = 2_000;
		} else if (texturedBlockLimit <= 2_000) {
			texturedBlockLimit = 3_000;
		} else if (texturedBlockLimit <= 3_000) {
			texturedBlockLimit = 6_000;
		} else {
			texturedBlockLimit = 1_000;
		}
	}

	public int getTexturedDistance() {
		return (texturedDistance == 16 || texturedDistance == 24 || texturedDistance == 32) ? texturedDistance : 24;
	}

	public void setTexturedDistance(int texturedDistance) {
		this.texturedDistance = (texturedDistance == 16 || texturedDistance == 24 || texturedDistance == 32) ? texturedDistance : 24;
	}

	public void cycleTexturedDistance() {
		if (texturedDistance <= 16) {
			texturedDistance = 24;
		} else if (texturedDistance <= 24) {
			texturedDistance = 32;
		} else {
			texturedDistance = 16;
		}
	}

	public int getPreviewOpacity() {
		if (previewOpacity < 10) return 10;
		if (previewOpacity > 100) return 100;
		return Math.round(previewOpacity / 5.0f) * 5;
	}

	public void setPreviewOpacity(int opacity) {
		int clamped = Math.max(10, Math.min(100, opacity));
		this.previewOpacity = Math.round(clamped / 5.0f) * 5;
	}

	public void stepOpacity(int delta) {
		setPreviewOpacity(getPreviewOpacity() + delta);
	}

	public int getPreviewAlpha() {
		return Math.round(getPreviewOpacity() * 255.0f / 100.0f) & 0xFF;
	}

	public boolean isTexturedBorders() {
		return texturedBorders;
	}

	public void setTexturedBorders(boolean texturedBorders) {
		this.texturedBorders = texturedBorders;
	}

	public void toggleTexturedBorders() {
		this.texturedBorders = !this.texturedBorders;
	}

	public BorderColor getBorderColor() {
		return borderColor != null ? borderColor : BorderColor.BLOCK_COLOR;
	}

	public void setBorderColor(BorderColor borderColor) {
		this.borderColor = borderColor != null ? borderColor : BorderColor.BLOCK_COLOR;
	}

	public void cycleBorderColor() {
		this.borderColor = getBorderColor().next();
	}

	public int getBorderOpacity() {
		if (borderOpacity < 25) return 25;
		if (borderOpacity > 100) return 100;
		return borderOpacity;
	}

	public void setBorderOpacity(int borderOpacity) {
		this.borderOpacity = Math.max(25, Math.min(100, borderOpacity));
	}

	public void cycleBorderOpacity() {
		if (borderOpacity <= 25) {
			borderOpacity = 50;
		} else if (borderOpacity <= 50) {
			borderOpacity = 75;
		} else if (borderOpacity <= 75) {
			borderOpacity = 100;
		} else {
			borderOpacity = 25;
		}
	}

	public int getBorderAlpha() {
		return Math.round(getBorderOpacity() * 255.0f / 100.0f) & 0xFF;
	}

	public QualityPreset getQualityPreset() {
		if (this.texturedDistance == 16 && this.texturedBlockLimit == 1_000 && this.ghostBlockLimit == 5_000) {
			return QualityPreset.LOW;
		}
		if (this.texturedDistance == 24 && this.texturedBlockLimit == 2_000 && this.ghostBlockLimit == 10_000) {
			return QualityPreset.BALANCED;
		}
		if (this.texturedDistance == 32 && this.texturedBlockLimit == 3_000 && this.ghostBlockLimit == 20_000) {
			return QualityPreset.HIGH;
		}
		return QualityPreset.CUSTOM;
	}

	public void applyQualityPreset(QualityPreset preset) {
		if (preset == QualityPreset.LOW) {
			this.texturedDistance = 16;
			this.texturedBlockLimit = 1_000;
			this.ghostBlockLimit = 5_000;
			this.ghostRenderDistance = 32;
		} else if (preset == QualityPreset.BALANCED) {
			this.texturedDistance = 24;
			this.texturedBlockLimit = 2_000;
			this.ghostBlockLimit = 10_000;
			this.ghostRenderDistance = 48;
		} else if (preset == QualityPreset.HIGH) {
			this.texturedDistance = 32;
			this.texturedBlockLimit = 3_000;
			this.ghostBlockLimit = 20_000;
			this.ghostRenderDistance = 64;
		}
	}

	public void cycleQualityPreset() {
		QualityPreset current = getQualityPreset();
		if (current == QualityPreset.LOW) {
			applyQualityPreset(QualityPreset.BALANCED);
		} else if (current == QualityPreset.BALANCED) {
			applyQualityPreset(QualityPreset.HIGH);
		} else if (current == QualityPreset.HIGH) {
			applyQualityPreset(QualityPreset.LOW);
		} else {
			applyQualityPreset(QualityPreset.BALANCED);
		}
	}

	public HudPosition getHudPosition() {
		return hudPosition != null ? hudPosition : HudPosition.TOP_LEFT;
	}

	public void setHudPosition(HudPosition hudPosition) {
		this.hudPosition = hudPosition != null ? hudPosition : HudPosition.TOP_LEFT;
	}

	public HudScale getHudScale() {
		return hudScale != null ? hudScale : HudScale.NORMAL;
	}

	public void setHudScale(HudScale hudScale) {
		this.hudScale = hudScale != null ? hudScale : HudScale.NORMAL;
	}

	public boolean isFirstRunHelpShown() {
		return firstRunHelpShown;
	}

	public void setFirstRunHelpShown(boolean firstRunHelpShown) {
		this.firstRunHelpShown = firstRunHelpShown;
	}

	public boolean isSampleHouseCopied() {
		return sampleHouseCopied;
	}

	public void setSampleHouseCopied(boolean sampleHouseCopied) {
		this.sampleHouseCopied = sampleHouseCopied;
	}

	public boolean isShowKeyHints() {
		return showKeyHints;
	}

	public void setShowKeyHints(boolean showKeyHints) {
		this.showKeyHints = showKeyHints;
	}

	public void toggleShowKeyHints() {
		this.showKeyHints = !this.showKeyHints;
	}

	public void load() {
		loadFromPath(getConfigPath());
	}

	public void loadFromPath(Path path) {
		if (path == null || !Files.exists(path)) {
			return;
		}

		try (Reader reader = Files.newBufferedReader(path)) {
			ShhhBuilderConfig loaded = GSON.fromJson(reader, ShhhBuilderConfig.class);
			if (loaded != null) {
				this.hudEnabled = loaded.hudEnabled;
				if (loaded.hudPosition != null) {
					this.hudPosition = loaded.hudPosition;
				}
				if (loaded.hudScale != null) {
					this.hudScale = loaded.hudScale;
				}
				if (loaded.ghostRenderDistance >= 16 && loaded.ghostRenderDistance <= 128) {
					this.ghostRenderDistance = loaded.ghostRenderDistance;
				} else {
					this.ghostRenderDistance = 48;
				}
				if (loaded.ghostBlockLimit == 5_000 || loaded.ghostBlockLimit == 10_000 || loaded.ghostBlockLimit == 20_000) {
					this.ghostBlockLimit = loaded.ghostBlockLimit;
				} else {
					this.ghostBlockLimit = 10_000;
				}
				if (loaded.previewStyle != null) {
					this.previewStyle = loaded.previewStyle;
				} else {
					this.previewStyle = PreviewStyle.TEXTURED;
				}
				if (loaded.texturedBlockLimit == 1_000 || loaded.texturedBlockLimit == 2_000 || loaded.texturedBlockLimit == 3_000 || loaded.texturedBlockLimit == 6_000) {
					this.texturedBlockLimit = loaded.texturedBlockLimit;
				} else {
					this.texturedBlockLimit = 2_000;
				}
				if (loaded.texturedDistance == 16 || loaded.texturedDistance == 24 || loaded.texturedDistance == 32) {
					this.texturedDistance = loaded.texturedDistance;
				} else {
					this.texturedDistance = 24;
				}
				if (loaded.previewOpacity >= 10 && loaded.previewOpacity <= 100) {
					this.previewOpacity = Math.round(loaded.previewOpacity / 5.0f) * 5;
				} else {
					this.previewOpacity = 45;
				}
				this.texturedBorders = loaded.texturedBorders;
				if (loaded.borderColor != null) {
					this.borderColor = loaded.borderColor;
				} else {
					this.borderColor = BorderColor.BLOCK_COLOR;
				}
				if (loaded.borderOpacity >= 25 && loaded.borderOpacity <= 100) {
					this.borderOpacity = loaded.borderOpacity;
				} else {
					this.borderOpacity = 100;
				}
				this.firstRunHelpShown = loaded.firstRunHelpShown;
				this.sampleHouseCopied = loaded.sampleHouseCopied;
				this.showKeyHints = loaded.showKeyHints;
				this.autoCheckFromInventory = loaded.autoCheckFromInventory;
				this.includeShulkerBoxes = loaded.includeShulkerBoxes;
				if (loaded.hudShowMode != null) {
					this.hudShowMode = loaded.hudShowMode;
				} else {
					this.hudShowMode = HudShowMode.MISSING_ONLY;
				}
			}
		} catch (Exception e) {
			ShhhBuilder.LOGGER.error("Failed to load Shhh Builder config from {}", path, e);
		}
	}

	public boolean isAutoCheckFromInventory() {
		return autoCheckFromInventory;
	}

	public void setAutoCheckFromInventory(boolean autoCheckFromInventory) {
		this.autoCheckFromInventory = autoCheckFromInventory;
	}

	public boolean isIncludeShulkerBoxes() {
		return includeShulkerBoxes;
	}

	public void setIncludeShulkerBoxes(boolean includeShulkerBoxes) {
		this.includeShulkerBoxes = includeShulkerBoxes;
	}

	public HudShowMode getHudShowMode() {
		return hudShowMode != null ? hudShowMode : HudShowMode.MISSING_ONLY;
	}

	public void setHudShowMode(HudShowMode hudShowMode) {
		this.hudShowMode = hudShowMode != null ? hudShowMode : HudShowMode.MISSING_ONLY;
	}

	public void cycleHudShowMode() {
		this.hudShowMode = getHudShowMode().next();
	}

	public void save() {
		saveToPath(getConfigPath());
	}

	public void saveToPath(Path path) {
		if (path == null) {
			return;
		}
		try {
			Path parent = path.getParent();
			if (parent != null && !Files.exists(parent)) {
				Files.createDirectories(parent);
			}
			Path tmpPath = path.resolveSibling(path.getFileName().toString() + ".tmp");
			try (Writer writer = Files.newBufferedWriter(tmpPath)) {
				GSON.toJson(this, writer);
			}
			try {
				Files.move(tmpPath, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
			} catch (AtomicMoveNotSupportedException e) {
				Files.move(tmpPath, path, StandardCopyOption.REPLACE_EXISTING);
			}
		} catch (Exception e) {
			ShhhBuilder.LOGGER.error("Failed to save Shhh Builder config to {}", path, e);
		}
	}
}
