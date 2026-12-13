package com.zui.notes.main.converter;

/* JADX INFO: loaded from: classes2.dex */
public class ConvertContract {
    public static final String TYPE = "type";
    public static final int TYPE_GRAFFITI = 4;
    public static final int TYPE_IMAGE = 1;
    public static final int TYPE_PLAIN = 0;
    public static final int TYPE_TODO = 2;
    public static final int TYPE_VOICE = 3;

    public static final class AINOTE {
        public static final String RAW_TEXT = "rawText";
    }

    public static final class GRAFFITI {
        public static final String BOTTOM_LINE = "bottomLine";
        public static final String BOTTOM_OFFSET_Y = "bottomOffsetY";
        public static final String CONTENT_HEIGHT = "contentHeight";
        public static final String FOLDER = "folder";
        public static final String HEIGHT = "height";
        public static final String MEMO_DATA_GRAFFITI = "memoDataGraffiti";
        public static final String NAME = "name";
        public static final String OFFSET_Y = "offsetY";
        public static final String SPAN_HEIGHT_TYPE = "graffitiSpanHeightType";
        public static final String TOP_LINE = "topLine";
        public static final String TOP_OFFSET_Y = "topOffsetY";
        public static final String WIDTH = "width";
    }

    public static final class IMAGE {
        public static final String FOLDER = "folder";
        public static final String HEIGHT = "height";
        public static final String LINECOUNT = "line_count";
        public static final String LOCATION = "location";
        public static final String NAME = "name";
        public static final String SCALE = "scale";
        public static final String SIZETYPE = "sizeType";
        public static final String WIDTH = "width";
    }

    public static final class PLAIN {
        public static final String TEXT = "text";
    }

    public static final class TODO {
        public static final String CHECK = "check";
        public static final String TEXT = "text";
    }

    public static final class VOICE {
        public static final String FOLDER = "folder";
        public static final String LENGTH = "length";
        public static final String NAME = "name";
        public static final String RESULT = "result";
    }
}
