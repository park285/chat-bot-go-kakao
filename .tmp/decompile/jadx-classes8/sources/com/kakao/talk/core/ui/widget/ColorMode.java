package com.kakao.talk.core.ui.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TdComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/core/ui/widget/ColorMode;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "DayNight", "DayOnly", "NightOnly", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ColorMode implements Parcelable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ColorMode[] $VALUES;
    public static final Parcelable.Creator<ColorMode> CREATOR;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final ColorMode DayNight = new ColorMode("DayNight", 0);
    public static final ColorMode DayOnly = new ColorMode("DayOnly", 1);
    public static final ColorMode NightOnly = new ColorMode("NightOnly", 2);

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.ColorMode$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TdComponent.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/ColorMode$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "a", "(I)Lcom/kakao/talk/core/ui/widget/ColorMode;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ColorMode a(int i) {
            Object next;
            Iterator it = ColorMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ColorMode) next).ordinal() == i) {
                    break;
                }
            }
            ColorMode colorMode = (ColorMode) next;
            return colorMode == null ? ColorMode.DayNight : colorMode;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ ColorMode[] $values() {
        return new ColorMode[]{DayNight, DayOnly, NightOnly};
    }

    static {
        ColorMode[] colorModeArr$values = $values();
        $VALUES = colorModeArr$values;
        $ENTRIES = EnumEntriesKt.a(colorModeArr$values);
        INSTANCE = new Companion(null);
        CREATOR = new Parcelable.Creator<ColorMode>() { // from class: com.kakao.talk.core.ui.widget.ColorMode.b
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ColorMode createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return ColorMode.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ColorMode[] newArray(int i) {
                return new ColorMode[i];
            }
        };
    }

    private ColorMode(String str, int i) {
    }

    public static EnumEntries<ColorMode> getEntries() {
        return $ENTRIES;
    }

    public static ColorMode valueOf(String str) {
        return (ColorMode) Enum.valueOf(ColorMode.class, str);
    }

    public static ColorMode[] values() {
        return (ColorMode[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeString(name());
    }
}
