package com.kakao.talk.core.ui.widget;

import S2.j;
import S2.q;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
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

/* JADX INFO: compiled from: TdTextButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0003./0B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b#\u0010\u001dR\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00061"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextButton;", "Lcom/kakao/talk/core/ui/widget/TdButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "k", "()V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "color", "setColor", "(Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;)V", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "size", "setSize", "(Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;)V", "p", "o", "", "y1", "Z", "hasUnderline", "A1", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "mColor", "B1", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "mSize", "TextButtonColor", "TextButtonSize", "TdTextButtonSavedState", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TdTextButton extends TdButton {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public TextButtonColor mColor;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public TextButtonSize mSize;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public boolean hasUnderline;

    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextButton$TdTextButtonSavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "state", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "color", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "size", "<init>", "(Landroid/os/Parcelable;Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "Landroid/os/Parcelable;", "c", "()Landroid/os/Parcelable;", "D", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "a", "()Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "E", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "b", "()Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TdTextButtonSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<TdTextButtonSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Parcelable state;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final TextButtonColor color;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final TextButtonSize size;

        /* JADX INFO: compiled from: TdTextButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<TdTextButtonSavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TdTextButtonSavedState createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new TdTextButtonSavedState(parcel.readParcelable(TdTextButtonSavedState.class.getClassLoader()), TextButtonColor.CREATOR.createFromParcel(parcel), TextButtonSize.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TdTextButtonSavedState[] newArray(int i) {
                return new TdTextButtonSavedState[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TdTextButtonSavedState(Parcelable parcelable, TextButtonColor textButtonColor, TextButtonSize textButtonSize) {
            super(parcelable);
            Intrinsics.j(parcelable, "state");
            Intrinsics.j(textButtonColor, "color");
            Intrinsics.j(textButtonSize, "size");
            this.state = parcelable;
            this.color = textButtonColor;
            this.size = textButtonSize;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TextButtonColor getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextButtonSize getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Parcelable getState() {
            return this.state;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.j(dest, "dest");
            dest.writeParcelable(this.state, flags);
            this.color.writeToParcel(dest, flags);
            this.size.writeToParcel(dest, flags);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "Black", "Gray", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TextButtonColor implements Parcelable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TextButtonColor[] $VALUES;
        public static final Parcelable.Creator<TextButtonColor> CREATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final TextButtonColor Black = new TextButtonColor("Black", 0);
        public static final TextButtonColor Gray = new TextButtonColor("Gray", 1);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextButton$TextButtonColor$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonColor;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final TextButtonColor a(int i) {
                Object next;
                Iterator it = TextButtonColor.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((TextButtonColor) next).ordinal() == i) {
                        break;
                    }
                }
                TextButtonColor textButtonColor = (TextButtonColor) next;
                return textButtonColor == null ? TextButtonColor.Black : textButtonColor;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: TdTextButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<TextButtonColor> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TextButtonColor createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return TextButtonColor.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextButtonColor[] newArray(int i) {
                return new TextButtonColor[i];
            }
        }

        private static final /* synthetic */ TextButtonColor[] $values() {
            return new TextButtonColor[]{Black, Gray};
        }

        static {
            TextButtonColor[] textButtonColorArr$values = $values();
            $VALUES = textButtonColorArr$values;
            $ENTRIES = EnumEntriesKt.a(textButtonColorArr$values);
            INSTANCE = new Companion(null);
            CREATOR = new b();
        }

        private TextButtonColor(String str, int i) {
        }

        public static EnumEntries<TextButtonColor> getEntries() {
            return $ENTRIES;
        }

        public static TextButtonColor valueOf(String str) {
            return (TextButtonColor) Enum.valueOf(TextButtonColor.class, str);
        }

        public static TextButtonColor[] values() {
            return (TextButtonColor[]) $VALUES.clone();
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
    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "Large", "Medium", "Small", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TextButtonSize implements Parcelable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TextButtonSize[] $VALUES;
        public static final Parcelable.Creator<TextButtonSize> CREATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final TextButtonSize Large = new TextButtonSize("Large", 0);
        public static final TextButtonSize Medium = new TextButtonSize("Medium", 1);
        public static final TextButtonSize Small = new TextButtonSize("Small", 2);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdTextButton$TextButtonSize$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdTextButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdTextButton$TextButtonSize;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final TextButtonSize a(int i) {
                Object next;
                Iterator it = TextButtonSize.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((TextButtonSize) next).ordinal() == i) {
                        break;
                    }
                }
                TextButtonSize textButtonSize = (TextButtonSize) next;
                return textButtonSize == null ? TextButtonSize.Large : textButtonSize;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: TdTextButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<TextButtonSize> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TextButtonSize createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return TextButtonSize.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TextButtonSize[] newArray(int i) {
                return new TextButtonSize[i];
            }
        }

        private static final /* synthetic */ TextButtonSize[] $values() {
            return new TextButtonSize[]{Large, Medium, Small};
        }

        static {
            TextButtonSize[] textButtonSizeArr$values = $values();
            $VALUES = textButtonSizeArr$values;
            $ENTRIES = EnumEntriesKt.a(textButtonSizeArr$values);
            INSTANCE = new Companion(null);
            CREATOR = new b();
        }

        private TextButtonSize(String str, int i) {
        }

        public static EnumEntries<TextButtonSize> getEntries() {
            return $ENTRIES;
        }

        public static TextButtonSize valueOf(String str) {
            return (TextButtonSize) Enum.valueOf(TextButtonSize.class, str);
        }

        public static TextButtonSize[] values() {
            return (TextButtonSize[]) $VALUES.clone();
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

    /* JADX INFO: compiled from: TdTextButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[TextButtonSize.values().length];
            try {
                iArr[TextButtonSize.Large.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextButtonSize.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextButtonSize.Small.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[ColorMode.values().length];
            try {
                iArr2[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[TextButtonColor.values().length];
            try {
                iArr3[TextButtonColor.Black.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[TextButtonColor.Gray.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            c = iArr3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdTextButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.kakao.talk.core.ui.widget.TdButton
    public void k() throws NoWhenBranchMatchedException {
        o(this.mColor);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o(TextButtonColor color) throws NoWhenBranchMatchedException {
        int i = a.c[color.ordinal()];
        if (i == 1) {
            int i2 = a.b[getColorModeDelegate().getColorMode().ordinal()];
            if (i2 == 1) {
                Context context = getContext();
                int i3 = j.u2;
                setTextColor(context.getColorStateList(i3));
                setIconTint(getContext().getColorStateList(i3));
                return;
            }
            if (i2 == 2) {
                Context context2 = getContext();
                int i4 = j.v2;
                setTextColor(context2.getColorStateList(i4));
                setIconTint(getContext().getColorStateList(i4));
                return;
            }
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Context context3 = getContext();
            int i5 = j.w2;
            setTextColor(context3.getColorStateList(i5));
            setIconTint(getContext().getColorStateList(i5));
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = a.b[getColorModeDelegate().getColorMode().ordinal()];
        if (i6 == 1) {
            Context context4 = getContext();
            int i7 = j.x2;
            setTextColor(context4.getColorStateList(i7));
            setIconTint(getContext().getColorStateList(i7));
            return;
        }
        if (i6 == 2) {
            Context context5 = getContext();
            int i8 = j.y2;
            setTextColor(context5.getColorStateList(i8));
            setIconTint(getContext().getColorStateList(i8));
            return;
        }
        if (i6 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        Context context6 = getContext();
        int i9 = j.z2;
        setTextColor(context6.getColorStateList(i9));
        setIconTint(getContext().getColorStateList(i9));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.kakao.talk.core.ui.widget.TdButton
    public void onRestoreInstanceState(Parcelable state) throws NoWhenBranchMatchedException {
        if (!(state instanceof TdTextButtonSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        TdTextButtonSavedState tdTextButtonSavedState = (TdTextButtonSavedState) state;
        super.onRestoreInstanceState(tdTextButtonSavedState.getState());
        this.mColor = tdTextButtonSavedState.getColor();
        this.mSize = tdTextButtonSavedState.getSize();
        o(this.mColor);
        p(this.mSize);
    }

    @Override // com.kakao.talk.core.ui.widget.TdButton
    public Parcelable onSaveInstanceState() {
        return new TdTextButtonSavedState(super.onSaveInstanceState(), this.mColor, this.mSize);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p(TextButtonSize size) throws NoWhenBranchMatchedException {
        float f;
        int i = a.a[size.ordinal()];
        if (i == 1) {
            f = 14.0f;
        } else if (i == 2) {
            f = 13.0f;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f = 12.0f;
        }
        setTextSize(f);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setColor(TextButtonColor color) throws NoWhenBranchMatchedException {
        Intrinsics.j(color, "color");
        this.mColor = color;
        o(color);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setSize(TextButtonSize size) throws NoWhenBranchMatchedException {
        Intrinsics.j(size, "size");
        this.mSize = size;
        p(size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence text, TextView.BufferType type) {
        if (!this.hasUnderline || text == null) {
            super/*android.widget.TextView*/.setText(text, type);
            return;
        }
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new UnderlineSpan(), 0, text.length(), 0);
        super/*android.widget.TextView*/.setText(spannableString, type);
    }

    public /* synthetic */ TdTextButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? c.B : i, (i3 & 8) != 0 ? l.h : i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TdTextButton(Context context, AttributeSet attributeSet, int i, int i2) throws NoWhenBranchMatchedException {
        super(context, attributeSet, i, i2);
        Intrinsics.j(context, "context");
        this.mColor = TextButtonColor.Black;
        this.mSize = TextButtonSize.Large;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.z0, i, i2);
        this.hasUnderline = typedArrayObtainStyledAttributes.getBoolean(q.A0, false);
        this.mColor = TextButtonColor.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(q.B0, 0));
        this.mSize = TextButtonSize.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(q.C0, 0));
        typedArrayObtainStyledAttributes.recycle();
        if (this.hasUnderline) {
            setText(getText());
        }
        setBackgroundTintList(context.getColorStateList(j.B2));
        setGravity(17);
        setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 16.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 6.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 16.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 6.0f));
        setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 4.0f));
        setIconGravity(4);
        setRippleColor(context.getColorStateList(j.T));
        setCornerRadius(0);
        o(this.mColor);
        p(this.mSize);
    }
}
