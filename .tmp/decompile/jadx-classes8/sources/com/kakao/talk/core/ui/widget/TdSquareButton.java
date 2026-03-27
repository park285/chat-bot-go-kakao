package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.j;
import S2.q;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.kakao.talk.activity.i;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u9.c;
import u9.l;
import z.d;

/* JADX INFO: compiled from: TdSquareButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001:\u0003<=>B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010\"J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b,\u0010&J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u001eJ\u000f\u0010.\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010\u001eJ\u000f\u0010/\u001a\u00020\u000fH\u0002¢\u0006\u0004\b/\u0010\u001eR\u0016\u00102\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006?"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSquareButton;", "Lcom/kakao/talk/core/ui/widget/TdButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "LIZ/a2;", "themeManager", "", "l", "(Landroid/content/Context;LIZ/a2;)Z", "k", "()V", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "size", "setSize", "(Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;)V", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "color", "setColor", "(Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;)V", "", "num", "setNum", "(Ljava/lang/String;)V", "p", "o", "s", "q", "r", "y1", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "mColor", "A1", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "mSize", "B1", "Z", "mIsIconOnly", "C1", "Ljava/lang/String;", "mNum", "SquareButtonColor", "SquareButtonSize", "TdSquareButtonSavedState", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomViewStyleable"})
@SourceDebugExtension
public final class TdSquareButton extends TdButton {
    public static final int Q1 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public SquareButtonSize mSize;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public boolean mIsIconOnly;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public String mNum;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public SquareButtonColor mColor;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "Yellow", "Gray", "Line", "Red", "RedAlpha", "RedLine", "SolidWhite", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SquareButtonColor implements Parcelable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SquareButtonColor[] $VALUES;
        public static final Parcelable.Creator<SquareButtonColor> CREATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final SquareButtonColor Yellow = new SquareButtonColor("Yellow", 0);
        public static final SquareButtonColor Gray = new SquareButtonColor("Gray", 1);
        public static final SquareButtonColor Line = new SquareButtonColor("Line", 2);
        public static final SquareButtonColor Red = new SquareButtonColor("Red", 3);
        public static final SquareButtonColor RedAlpha = new SquareButtonColor("RedAlpha", 4);
        public static final SquareButtonColor RedLine = new SquareButtonColor("RedLine", 5);
        public static final SquareButtonColor SolidWhite = new SquareButtonColor("SolidWhite", 6);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdSquareButton$SquareButtonColor$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdSquareButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SquareButtonColor a(int i) {
                Object next;
                Iterator it = SquareButtonColor.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((SquareButtonColor) next).ordinal() == i) {
                        break;
                    }
                }
                SquareButtonColor squareButtonColor = (SquareButtonColor) next;
                return squareButtonColor == null ? SquareButtonColor.Yellow : squareButtonColor;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: TdSquareButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<SquareButtonColor> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SquareButtonColor createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return SquareButtonColor.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SquareButtonColor[] newArray(int i) {
                return new SquareButtonColor[i];
            }
        }

        private static final /* synthetic */ SquareButtonColor[] $values() {
            return new SquareButtonColor[]{Yellow, Gray, Line, Red, RedAlpha, RedLine, SolidWhite};
        }

        static {
            SquareButtonColor[] squareButtonColorArr$values = $values();
            $VALUES = squareButtonColorArr$values;
            $ENTRIES = EnumEntriesKt.a(squareButtonColorArr$values);
            INSTANCE = new Companion(null);
            CREATOR = new b();
        }

        private SquareButtonColor(String str, int i) {
        }

        public static EnumEntries<SquareButtonColor> getEntries() {
            return $ENTRIES;
        }

        public static SquareButtonColor valueOf(String str) {
            return (SquareButtonColor) Enum.valueOf(SquareButtonColor.class, str);
        }

        public static SquareButtonColor[] values() {
            return (SquareButtonColor[]) $VALUES.clone();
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "Large", "Medium", "Small", "XSmall", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SquareButtonSize implements Parcelable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SquareButtonSize[] $VALUES;
        public static final Parcelable.Creator<SquareButtonSize> CREATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final SquareButtonSize Large = new SquareButtonSize("Large", 0);
        public static final SquareButtonSize Medium = new SquareButtonSize("Medium", 1);
        public static final SquareButtonSize Small = new SquareButtonSize("Small", 2);
        public static final SquareButtonSize XSmall = new SquareButtonSize("XSmall", 3);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdSquareButton$SquareButtonSize$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdSquareButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final SquareButtonSize a(int i) {
                Object next;
                Iterator it = SquareButtonSize.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((SquareButtonSize) next).ordinal() == i) {
                        break;
                    }
                }
                SquareButtonSize squareButtonSize = (SquareButtonSize) next;
                return squareButtonSize == null ? SquareButtonSize.Large : squareButtonSize;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: TdSquareButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<SquareButtonSize> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final SquareButtonSize createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return SquareButtonSize.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SquareButtonSize[] newArray(int i) {
                return new SquareButtonSize[i];
            }
        }

        private static final /* synthetic */ SquareButtonSize[] $values() {
            return new SquareButtonSize[]{Large, Medium, Small, XSmall};
        }

        static {
            SquareButtonSize[] squareButtonSizeArr$values = $values();
            $VALUES = squareButtonSizeArr$values;
            $ENTRIES = EnumEntriesKt.a(squareButtonSizeArr$values);
            INSTANCE = new Companion(null);
            CREATOR = new b();
        }

        private SquareButtonSize(String str, int i) {
        }

        public static EnumEntries<SquareButtonSize> getEntries() {
            return $ENTRIES;
        }

        public static SquareButtonSize valueOf(String str) {
            return (SquareButtonSize) Enum.valueOf(SquareButtonSize.class, str);
        }

        public static SquareButtonSize[] values() {
            return (SquareButtonSize[]) $VALUES.clone();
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

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdSquareButton$TdSquareButtonSavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "state", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "color", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "size", "", "isIconOnly", "<init>", "(Landroid/os/Parcelable;Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "Landroid/os/Parcelable;", "c", "()Landroid/os/Parcelable;", "D", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "a", "()Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonColor;", "E", "Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "b", "()Lcom/kakao/talk/core/ui/widget/TdSquareButton$SquareButtonSize;", "F", "Z", "h", "()Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TdSquareButtonSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<TdSquareButtonSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Parcelable state;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final SquareButtonColor color;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final SquareButtonSize size;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public final boolean isIconOnly;

        /* JADX INFO: compiled from: TdSquareButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<TdSquareButtonSavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TdSquareButtonSavedState createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new TdSquareButtonSavedState(parcel.readParcelable(TdSquareButtonSavedState.class.getClassLoader()), SquareButtonColor.CREATOR.createFromParcel(parcel), SquareButtonSize.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TdSquareButtonSavedState[] newArray(int i) {
                return new TdSquareButtonSavedState[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TdSquareButtonSavedState(Parcelable parcelable, SquareButtonColor squareButtonColor, SquareButtonSize squareButtonSize, boolean z) {
            super(parcelable);
            Intrinsics.j(parcelable, "state");
            Intrinsics.j(squareButtonColor, "color");
            Intrinsics.j(squareButtonSize, "size");
            this.state = parcelable;
            this.color = squareButtonColor;
            this.size = squareButtonSize;
            this.isIconOnly = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SquareButtonColor getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final SquareButtonSize getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Parcelable getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsIconOnly() {
            return this.isIconOnly;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeParcelable(this.state, flags);
            this.color.writeToParcel(dest, flags);
            this.size.writeToParcel(dest, flags);
            dest.writeInt(this.isIconOnly ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: TdSquareButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[SquareButtonSize.values().length];
            try {
                iArr[SquareButtonSize.Large.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SquareButtonSize.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SquareButtonSize.Small.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SquareButtonSize.XSmall.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[ColorMode.values().length];
            try {
                iArr2[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
            int[] iArr3 = new int[SquareButtonColor.values().length];
            try {
                iArr3[SquareButtonColor.Yellow.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[SquareButtonColor.Gray.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[SquareButtonColor.Line.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[SquareButtonColor.Red.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[SquareButtonColor.RedAlpha.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[SquareButtonColor.RedLine.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[SquareButtonColor.SolidWhite.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            c = iArr3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdSquareButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.kakao.talk.core.ui.widget.TdButton
    public void k() throws NoWhenBranchMatchedException {
        o(this.mColor);
    }

    @Override // com.kakao.talk.core.ui.widget.TdButton
    public boolean l(Context context, a2 themeManager) {
        Intrinsics.j(context, "context");
        Intrinsics.j(themeManager, "themeManager");
        return getColorModeDelegate().getColorMode() == ColorMode.DayNight && super.l(context, themeManager);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o(SquareButtonColor color) throws NoWhenBranchMatchedException {
        switch (a.c[color.ordinal()]) {
            case 1:
                int i = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.j));
                    Context context = getContext();
                    int i2 = j.K;
                    setTextColor(context.getColorStateList(i2));
                    setIconTint(getContext().getColorStateList(i2));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                } else if (i == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.k));
                    Context context2 = getContext();
                    int i3 = j.L;
                    setTextColor(context2.getColorStateList(i3));
                    setIconTint(getContext().getColorStateList(i3));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    setBackgroundTintList(getContext().getColorStateList(j.l));
                    Context context3 = getContext();
                    int i4 = j.M;
                    setTextColor(context3.getColorStateList(i4));
                    setIconTint(getContext().getColorStateList(i4));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                }
                if (isInEditMode() || !getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                    return;
                }
                Context context4 = getContext();
                Intrinsics.i(context4, "getContext(...)");
                if (l(context4, getThemeManager())) {
                    s();
                    return;
                }
                return;
            case 2:
                int i5 = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i5 == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.a));
                    Context context5 = getContext();
                    int i6 = j.s;
                    setTextColor(context5.getColorStateList(i6));
                    setIconTint(getContext().getColorStateList(i6));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                } else if (i5 == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.b));
                    Context context6 = getContext();
                    int i7 = j.t;
                    setTextColor(context6.getColorStateList(i7));
                    setIconTint(getContext().getColorStateList(i7));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                } else {
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    setBackgroundTintList(getContext().getColorStateList(j.c));
                    Context context7 = getContext();
                    int i8 = j.u;
                    setTextColor(context7.getColorStateList(i8));
                    setIconTint(getContext().getColorStateList(i8));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
                }
                if (isInEditMode() || !getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                    return;
                }
                Context context8 = getContext();
                Intrinsics.i(context8, "getContext(...)");
                if (l(context8, getThemeManager())) {
                    q();
                    return;
                }
                return;
            case 3:
                int i9 = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i9 == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.B2));
                    Context context9 = getContext();
                    int i10 = j.v;
                    setTextColor(context9.getColorStateList(i10));
                    setIconTint(getContext().getColorStateList(i10));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.Z));
                } else if (i9 == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.B2));
                    Context context10 = getContext();
                    int i11 = j.w;
                    setTextColor(context10.getColorStateList(i11));
                    setIconTint(getContext().getColorStateList(i11));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.M0));
                } else {
                    if (i9 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    setBackgroundTintList(getContext().getColorStateList(j.B2));
                    Context context11 = getContext();
                    int i12 = j.x;
                    setTextColor(context11.getColorStateList(i12));
                    setIconTint(getContext().getColorStateList(i12));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.z1));
                }
                if (isInEditMode() || !getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                    return;
                }
                Context context12 = getContext();
                Intrinsics.i(context12, "getContext(...)");
                if (l(context12, getThemeManager())) {
                    r();
                    return;
                }
                return;
            case 4:
                int i13 = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i13 == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.d));
                    Context context13 = getContext();
                    int i14 = j.y;
                    setTextColor(context13.getColorStateList(i14));
                    setIconTint(getContext().getColorStateList(i14));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                    return;
                }
                if (i13 == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.e));
                    Context context14 = getContext();
                    int i15 = j.z;
                    setTextColor(context14.getColorStateList(i15));
                    setIconTint(getContext().getColorStateList(i15));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                    return;
                }
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                setBackgroundTintList(getContext().getColorStateList(j.f));
                Context context15 = getContext();
                int i16 = j.A;
                setTextColor(context15.getColorStateList(i16));
                setIconTint(getContext().getColorStateList(i16));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                return;
            case 5:
                int i17 = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i17 == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.g));
                    Context context16 = getContext();
                    int i18 = j.B;
                    setTextColor(context16.getColorStateList(i18));
                    setIconTint(getContext().getColorStateList(i18));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                    return;
                }
                if (i17 == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.h));
                    Context context17 = getContext();
                    int i19 = j.C;
                    setTextColor(context17.getColorStateList(i19));
                    setIconTint(getContext().getColorStateList(i19));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                    return;
                }
                if (i17 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                setBackgroundTintList(getContext().getColorStateList(j.i));
                Context context18 = getContext();
                int i20 = j.D;
                setTextColor(context18.getColorStateList(i20));
                setIconTint(getContext().getColorStateList(i20));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
                return;
            case 6:
                int i21 = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i21 == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.B2));
                    Context context19 = getContext();
                    int i22 = j.E;
                    setTextColor(context19.getColorStateList(i22));
                    setIconTint(getContext().getColorStateList(i22));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.m));
                    return;
                }
                if (i21 == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.B2));
                    Context context20 = getContext();
                    int i23 = j.F;
                    setTextColor(context20.getColorStateList(i23));
                    setIconTint(getContext().getColorStateList(i23));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.n));
                    return;
                }
                if (i21 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                setBackgroundTintList(getContext().getColorStateList(j.B2));
                Context context21 = getContext();
                int i24 = j.G;
                setTextColor(context21.getColorStateList(i24));
                setIconTint(getContext().getColorStateList(i24));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
                setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                setStrokeColor(getContext().getColorStateList(j.o));
                return;
            case 7:
                int i25 = a.b[getColorModeDelegate().getColorMode().ordinal()];
                if (i25 == 1) {
                    setBackgroundTintList(getContext().getColorStateList(j.w0));
                    Context context22 = getContext();
                    int i26 = j.H;
                    setTextColor(context22.getColorStateList(i26));
                    setIconTint(getContext().getColorStateList(i26));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.p));
                    return;
                }
                if (i25 == 2) {
                    setBackgroundTintList(getContext().getColorStateList(j.j1));
                    Context context23 = getContext();
                    int i27 = j.I;
                    setTextColor(context23.getColorStateList(i27));
                    setIconTint(getContext().getColorStateList(i27));
                    setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                    setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                    setStrokeColor(getContext().getColorStateList(j.q));
                    return;
                }
                if (i25 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                setBackgroundTintList(getContext().getColorStateList(j.W1));
                Context context24 = getContext();
                int i28 = j.J;
                setTextColor(context24.getColorStateList(i28));
                setIconTint(getContext().getColorStateList(i28));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
                setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                setStrokeColor(getContext().getColorStateList(j.r));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.kakao.talk.core.ui.widget.TdButton
    public void onRestoreInstanceState(Parcelable state) throws NoWhenBranchMatchedException {
        if (!(state instanceof TdSquareButtonSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        TdSquareButtonSavedState tdSquareButtonSavedState = (TdSquareButtonSavedState) state;
        super.onRestoreInstanceState(tdSquareButtonSavedState.getState());
        this.mColor = tdSquareButtonSavedState.getColor();
        this.mSize = tdSquareButtonSavedState.getSize();
        this.mIsIconOnly = tdSquareButtonSavedState.getIsIconOnly();
        o(this.mColor);
        p(this.mSize);
    }

    @Override // com.kakao.talk.core.ui.widget.TdButton
    public Parcelable onSaveInstanceState() {
        return new TdSquareButtonSavedState(super.onSaveInstanceState(), this.mColor, this.mSize, this.mIsIconOnly);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p(SquareButtonSize size) throws NoWhenBranchMatchedException {
        if (this.mIsIconOnly) {
            SquareButtonSize.Companion companion = SquareButtonSize.INSTANCE;
        }
        int i = a.a[size.ordinal()];
        if (i == 1) {
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 48.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 48.0f));
            setTextSize(15.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 20.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 6.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 20.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 6.0f));
            setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 6.0f));
            setCornerRadius((int) (Resources.getSystem().getDisplayMetrics().density * 8.0f));
            Typeface typefaceCreate = Typeface.create(getTypeface(), 500, false);
            Intrinsics.i(typefaceCreate, "create(...)");
            setTypeface(typefaceCreate);
            return;
        }
        if (i == 2) {
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 38.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 38.0f));
            setTextSize(14.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 18.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f), (int) (18 * Resources.getSystem().getDisplayMetrics().density), (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f));
            setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            setCornerRadius((int) (Resources.getSystem().getDisplayMetrics().density * 8.0f));
            Typeface typefaceCreate2 = Typeface.create(getTypeface(), 400, false);
            Intrinsics.i(typefaceCreate2, "create(...)");
            setTypeface(typefaceCreate2);
            return;
        }
        if (i == 3) {
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 32.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 32.0f));
            setTextSize(this.mIsIconOnly ? 0.0f : 13.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 1.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
            setIconPadding(this.mIsIconOnly ? 0 : (int) (Resources.getSystem().getDisplayMetrics().density * 4.0f));
            setCornerRadius((int) (Resources.getSystem().getDisplayMetrics().density * 6.0f));
            Typeface typefaceCreate3 = Typeface.create(getTypeface(), 400, false);
            Intrinsics.i(typefaceCreate3, "create(...)");
            setTypeface(typefaceCreate3);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 28.0f));
        setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 28.0f));
        setTextSize(12.0f);
        setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 9.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 1.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 9.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
        setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 3.0f));
        setCornerRadius((int) (Resources.getSystem().getDisplayMetrics().density * 6.0f));
        Typeface typefaceCreate4 = Typeface.create(getTypeface(), 400, false);
        Intrinsics.i(typefaceCreate4, "create(...)");
        setTypeface(typefaceCreate4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q() {
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int iB = a2.B(themeManager, context, m00.b.l, 0, (i.a) null, 12, (Object) null);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 50), iB});
        setTextColor(colorStateList);
        setIconTint(colorStateList);
        setBackgroundTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 4), c50.b.b(iB, 12)}));
        setRippleColor(ColorStateList.valueOf(c50.b.b(iB, 6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int iB = a2.B(themeManager, context, m00.b.l, 0, (i.a) null, 12, (Object) null);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 50), iB});
        setTextColor(colorStateList);
        setIconTint(colorStateList);
        setStrokeColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 14), c50.b.b(iB, 20)}));
        setRippleColor(ColorStateList.valueOf(c50.b.b(iB, 8)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        int iB;
        int iB2;
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int iB3 = a2.B(themeManager, context, m00.b.c, 0, (i.a) null, 12, (Object) null);
        setTextColor(iB3);
        setIconTint(ColorStateList.valueOf(iB3));
        if (getThemeManager().V()) {
            a2 themeManager2 = getThemeManager();
            Context context2 = getContext();
            Intrinsics.i(context2, "getContext(...)");
            iB = a2.B(themeManager2, context2, m00.b.i, 0, (i.a) null, 12, (Object) null);
        } else {
            a2 themeManager3 = getThemeManager();
            Context context3 = getContext();
            Intrinsics.i(context3, "getContext(...)");
            iB = a2.B(themeManager3, context3, m00.b.l, 0, (i.a) null, 12, (Object) null);
        }
        setBackgroundTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 30), iB}));
        if (getThemeManager().V()) {
            iB2 = D2.b.getColor(getContext(), j.q2);
        } else {
            a2 themeManager4 = getThemeManager();
            Context context4 = getContext();
            Intrinsics.i(context4, "getContext(...)");
            iB2 = a2.B(themeManager4, context4, m00.b.g, 0, (i.a) null, 12, (Object) null);
        }
        setRippleColor(ColorStateList.valueOf(iB2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setColor(SquareButtonColor color) throws NoWhenBranchMatchedException {
        Intrinsics.j(color, "color");
        this.mColor = color;
        o(color);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setNum(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.mNum
            if (r0 == 0) goto L3a
            java.lang.CharSequence r1 = r6.getText()
            java.lang.String r2 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.i(r1, r2)
            r3 = 2
            r4 = 0
            r5 = 0
            boolean r1 = kotlin.text.StringsKt__StringsKt.q1(r1, r0, r5, r3, r4)
            if (r1 == 0) goto L3a
            java.lang.CharSequence r1 = r6.getText()
            kotlin.jvm.internal.Intrinsics.i(r1, r2)
            int r0 = r0.length()
            java.lang.CharSequence r2 = r6.getText()
            int r2 = r2.length()
            java.lang.CharSequence r0 = r1.subSequence(r0, r2)
            java.lang.String r0 = r0.toString()
            java.lang.CharSequence r0 = kotlin.text.StringsKt__StringsKt.P1(r0)
            java.lang.String r0 = r0.toString()
            goto L42
        L3a:
            java.lang.CharSequence r0 = r6.getText()
            java.lang.String r0 = r0.toString()
        L42:
            r6.mNum = r7
            android.widget.TextView$BufferType r7 = android.widget.TextView.BufferType.NORMAL
            r6.setText(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.ui.widget.TdSquareButton.setNum(java.lang.String):void");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setSize(SquareButtonSize size) throws NoWhenBranchMatchedException {
        Intrinsics.j(size, "size");
        this.mSize = size;
        p(size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence text, TextView.BufferType type) {
        if (this.mSize != SquareButtonSize.Large || this.mNum == null) {
            super/*android.widget.TextView*/.setText(text, type);
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = this.mNum;
        if (str == null) {
            str = "";
        }
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.append((CharSequence) " ");
        if (text == null) {
            text = "";
        }
        spannableStringBuilder.append(text);
        StyleSpan styleSpan = new StyleSpan(1);
        String str2 = this.mNum;
        spannableStringBuilder.setSpan(styleSpan, 0, str2 != null ? str2.length() : 0, 33);
        super/*android.widget.TextView*/.setText(spannableStringBuilder, type);
    }

    public /* synthetic */ TdSquareButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? c.B : i, (i3 & 8) != 0 ? l.h : i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdSquareButton(Context context, AttributeSet attributeSet, int i, int i2) throws NoWhenBranchMatchedException {
        super(new d(context, i2), attributeSet, i, 0, 8, null);
        Intrinsics.j(context, "context");
        this.mColor = SquareButtonColor.Yellow;
        this.mSize = SquareButtonSize.Large;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.u0, i, i2);
        this.mColor = SquareButtonColor.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(q.v0, 0));
        this.mSize = SquareButtonSize.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(q.y0, 0));
        this.mIsIconOnly = typedArrayObtainStyledAttributes.getBoolean(q.w0, false);
        this.mNum = typedArrayObtainStyledAttributes.getString(q.x0);
        typedArrayObtainStyledAttributes.recycle();
        o(this.mColor);
        p(this.mSize);
        setNum(this.mNum);
    }
}
