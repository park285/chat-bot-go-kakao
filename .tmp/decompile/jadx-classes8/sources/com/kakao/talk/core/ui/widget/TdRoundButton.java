package com.kakao.talk.core.ui.widget;

import IZ.a2;
import S2.j;
import S2.q;
import T9.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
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

/* JADX INFO: compiled from: TdRoundButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001:\u0003'()B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0013J\u0017\u0010 \u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010\u0017R\u0016\u0010#\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006*"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRoundButton;", "Lcom/kakao/talk/core/ui/widget/TdButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "k", "()V", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "color", "setColor", "(Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;)V", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "size", "setSize", "(Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;)V", "r", "s", "q", "p", "o", "y1", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "mColor", "A1", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "mSize", "RoundButtonColor", "RoundButtonSize", "TdRoundButtonSavedState", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class TdRoundButton extends TdButton {

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public RoundButtonSize mSize;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public RoundButtonColor mColor;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "Yellow", "Gray", "GrayLine", "White", "WhiteLine", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RoundButtonColor implements Parcelable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RoundButtonColor[] $VALUES;
        public static final Parcelable.Creator<RoundButtonColor> CREATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final RoundButtonColor Yellow = new RoundButtonColor("Yellow", 0);
        public static final RoundButtonColor Gray = new RoundButtonColor("Gray", 1);
        public static final RoundButtonColor GrayLine = new RoundButtonColor("GrayLine", 2);
        public static final RoundButtonColor White = new RoundButtonColor("White", 3);
        public static final RoundButtonColor WhiteLine = new RoundButtonColor("WhiteLine", 4);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdRoundButton$RoundButtonColor$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdRoundButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final RoundButtonColor a(int i) {
                Object next;
                Iterator it = RoundButtonColor.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((RoundButtonColor) next).ordinal() == i) {
                        break;
                    }
                }
                RoundButtonColor roundButtonColor = (RoundButtonColor) next;
                return roundButtonColor == null ? RoundButtonColor.Yellow : roundButtonColor;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: TdRoundButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<RoundButtonColor> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RoundButtonColor createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return RoundButtonColor.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RoundButtonColor[] newArray(int i) {
                return new RoundButtonColor[i];
            }
        }

        private static final /* synthetic */ RoundButtonColor[] $values() {
            return new RoundButtonColor[]{Yellow, Gray, GrayLine, White, WhiteLine};
        }

        static {
            RoundButtonColor[] roundButtonColorArr$values = $values();
            $VALUES = roundButtonColorArr$values;
            $ENTRIES = EnumEntriesKt.a(roundButtonColorArr$values);
            INSTANCE = new Companion(null);
            CREATOR = new b();
        }

        private RoundButtonColor(String str, int i) {
        }

        public static EnumEntries<RoundButtonColor> getEntries() {
            return $ENTRIES;
        }

        public static RoundButtonColor valueOf(String str) {
            return (RoundButtonColor) Enum.valueOf(RoundButtonColor.class, str);
        }

        public static RoundButtonColor[] values() {
            return (RoundButtonColor[]) $VALUES.clone();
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
    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Companion", "a", "XLarge", "Large", "Medium", "Small", "XSmall", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RoundButtonSize implements Parcelable {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RoundButtonSize[] $VALUES;
        public static final Parcelable.Creator<RoundButtonSize> CREATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final RoundButtonSize XLarge = new RoundButtonSize("XLarge", 0);
        public static final RoundButtonSize Large = new RoundButtonSize("Large", 1);
        public static final RoundButtonSize Medium = new RoundButtonSize("Medium", 2);
        public static final RoundButtonSize Small = new RoundButtonSize("Small", 3);
        public static final RoundButtonSize XSmall = new RoundButtonSize("XSmall", 4);

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.TdRoundButton$RoundButtonSize$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: TdRoundButton.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "a", "(I)Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final RoundButtonSize a(int i) {
                Object next;
                Iterator it = RoundButtonSize.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((RoundButtonSize) next).ordinal() == i) {
                        break;
                    }
                }
                RoundButtonSize roundButtonSize = (RoundButtonSize) next;
                return roundButtonSize == null ? RoundButtonSize.Large : roundButtonSize;
            }

            public Companion() {
            }
        }

        /* JADX INFO: compiled from: TdRoundButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<RoundButtonSize> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RoundButtonSize createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return RoundButtonSize.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final RoundButtonSize[] newArray(int i) {
                return new RoundButtonSize[i];
            }
        }

        private static final /* synthetic */ RoundButtonSize[] $values() {
            return new RoundButtonSize[]{XLarge, Large, Medium, Small, XSmall};
        }

        static {
            RoundButtonSize[] roundButtonSizeArr$values = $values();
            $VALUES = roundButtonSizeArr$values;
            $ENTRIES = EnumEntriesKt.a(roundButtonSizeArr$values);
            INSTANCE = new Companion(null);
            CREATOR = new b();
        }

        private RoundButtonSize(String str, int i) {
        }

        public static EnumEntries<RoundButtonSize> getEntries() {
            return $ENTRIES;
        }

        public static RoundButtonSize valueOf(String str) {
            return (RoundButtonSize) Enum.valueOf(RoundButtonSize.class, str);
        }

        public static RoundButtonSize[] values() {
            return (RoundButtonSize[]) $VALUES.clone();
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

    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/kakao/talk/core/ui/widget/TdRoundButton$TdRoundButtonSavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "state", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "color", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "size", "<init>", "(Landroid/os/Parcelable;Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "C", "Landroid/os/Parcelable;", "c", "()Landroid/os/Parcelable;", "D", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "a", "()Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonColor;", "E", "Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "b", "()Lcom/kakao/talk/core/ui/widget/TdRoundButton$RoundButtonSize;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TdRoundButtonSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<TdRoundButtonSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        public final Parcelable state;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        public final RoundButtonColor color;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final RoundButtonSize size;

        /* JADX INFO: compiled from: TdRoundButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<TdRoundButtonSavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TdRoundButtonSavedState createFromParcel(Parcel parcel) {
                Intrinsics.j(parcel, "parcel");
                return new TdRoundButtonSavedState(parcel.readParcelable(TdRoundButtonSavedState.class.getClassLoader()), RoundButtonColor.CREATOR.createFromParcel(parcel), RoundButtonSize.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TdRoundButtonSavedState[] newArray(int i) {
                return new TdRoundButtonSavedState[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TdRoundButtonSavedState(Parcelable parcelable, RoundButtonColor roundButtonColor, RoundButtonSize roundButtonSize) {
            super(parcelable);
            Intrinsics.j(parcelable, "state");
            Intrinsics.j(roundButtonColor, "color");
            Intrinsics.j(roundButtonSize, "size");
            this.state = parcelable;
            this.color = roundButtonColor;
            this.size = roundButtonSize;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RoundButtonColor getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RoundButtonSize getSize() {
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

    /* JADX INFO: compiled from: TdRoundButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[RoundButtonSize.values().length];
            try {
                iArr[RoundButtonSize.XLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoundButtonSize.Large.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoundButtonSize.Medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RoundButtonSize.Small.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RoundButtonSize.XSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[ColorMode.values().length];
            try {
                iArr2[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
            int[] iArr3 = new int[RoundButtonColor.values().length];
            try {
                iArr3[RoundButtonColor.Yellow.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[RoundButtonColor.Gray.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[RoundButtonColor.GrayLine.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[RoundButtonColor.White.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[RoundButtonColor.WhiteLine.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            c = iArr3;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdRoundButton(Context context, AttributeSet attributeSet) {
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
    public final void o(RoundButtonColor color) throws NoWhenBranchMatchedException {
        int i = a.c[color.ordinal()];
        if (i == 1) {
            if (!isInEditMode() && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                Context context = getContext();
                Intrinsics.i(context, "getContext(...)");
                if (l(context, getThemeManager())) {
                    s();
                    return;
                }
            }
            int i2 = a.b[getColorModeDelegate().getColorMode().ordinal()];
            if (i2 == 1) {
                setBackgroundTintList(getContext().getColorStateList(j.j));
                Context context2 = getContext();
                int i3 = j.K;
                setTextColor(context2.getColorStateList(i3));
                setIconTint(getContext().getColorStateList(i3));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                return;
            }
            if (i2 == 2) {
                setBackgroundTintList(getContext().getColorStateList(j.k));
                Context context3 = getContext();
                int i4 = j.L;
                setTextColor(context3.getColorStateList(i4));
                setIconTint(getContext().getColorStateList(i4));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                return;
            }
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setBackgroundTintList(getContext().getColorStateList(j.l));
            Context context4 = getContext();
            int i5 = j.M;
            setTextColor(context4.getColorStateList(i5));
            setIconTint(getContext().getColorStateList(i5));
            setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
            return;
        }
        if (i == 2) {
            if (!isInEditMode() && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                Context context5 = getContext();
                Intrinsics.i(context5, "getContext(...)");
                if (l(context5, getThemeManager())) {
                    q();
                    return;
                }
            }
            int i6 = a.b[getColorModeDelegate().getColorMode().ordinal()];
            if (i6 == 1) {
                setBackgroundTintList(getContext().getColorStateList(j.a));
                Context context6 = getContext();
                int i7 = j.s;
                setTextColor(context6.getColorStateList(i7));
                setIconTint(getContext().getColorStateList(i7));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                return;
            }
            if (i6 == 2) {
                setBackgroundTintList(getContext().getColorStateList(j.b));
                Context context7 = getContext();
                int i8 = j.t;
                setTextColor(context7.getColorStateList(i8));
                setIconTint(getContext().getColorStateList(i8));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                return;
            }
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setBackgroundTintList(getContext().getColorStateList(j.c));
            Context context8 = getContext();
            int i9 = j.u;
            setTextColor(context8.getColorStateList(i9));
            setIconTint(getContext().getColorStateList(i9));
            setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
            return;
        }
        if (i == 3) {
            if (!isInEditMode() && getCustomThemeDelegate().getIsCustomThemeAllowed()) {
                Context context9 = getContext();
                Intrinsics.i(context9, "getContext(...)");
                if (l(context9, getThemeManager())) {
                    p();
                    return;
                }
            }
            int i10 = a.b[getColorModeDelegate().getColorMode().ordinal()];
            if (i10 == 1) {
                setBackgroundTintList(getContext().getColorStateList(j.B2));
                Context context10 = getContext();
                int i11 = j.f2;
                setTextColor(context10.getColorStateList(i11));
                setIconTint(getContext().getColorStateList(i11));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.T)));
                setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                setStrokeColor(getContext().getColorStateList(j.Z1));
                return;
            }
            if (i10 == 2) {
                setBackgroundTintList(getContext().getColorStateList(j.B2));
                Context context11 = getContext();
                int i12 = j.g2;
                setTextColor(context11.getColorStateList(i12));
                setIconTint(getContext().getColorStateList(i12));
                setRippleColor(ColorStateList.valueOf(getContext().getColor(j.G0)));
                setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
                setStrokeColor(getContext().getColorStateList(j.a2));
                return;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            setBackgroundTintList(getContext().getColorStateList(j.B2));
            Context context12 = getContext();
            int i13 = j.h2;
            setTextColor(context12.getColorStateList(i13));
            setIconTint(getContext().getColorStateList(i13));
            setRippleColor(ColorStateList.valueOf(getContext().getColor(j.t1)));
            setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
            setStrokeColor(getContext().getColorStateList(j.b2));
            return;
        }
        if (i != 4) {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            Context context13 = getContext();
            int i14 = j.B2;
            setBackgroundTintList(context13.getColorStateList(i14));
            Context context14 = getContext();
            int i15 = j.l2;
            setTextColor(context14.getColorStateList(i15));
            setIconTint(getContext().getColorStateList(i15));
            setRippleColor(ColorStateList.valueOf(getContext().getColor(i14)));
            setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
            setStrokeColor(getContext().getColorStateList(i15));
            return;
        }
        int i16 = a.b[getColorModeDelegate().getColorMode().ordinal()];
        if (i16 == 1) {
            setBackgroundTintList(getContext().getColorStateList(j.w0));
            Context context15 = getContext();
            int i17 = j.i2;
            setTextColor(context15.getColorStateList(i17));
            setIconTint(getContext().getColorStateList(i17));
            setRippleColor(ColorStateList.valueOf(getContext().getColor(j.X)));
            setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 0.5f));
            setStrokeColor(getContext().getColorStateList(j.c2));
            return;
        }
        if (i16 == 2) {
            setBackgroundTintList(getContext().getColorStateList(j.j1));
            Context context16 = getContext();
            int i18 = j.j2;
            setTextColor(context16.getColorStateList(i18));
            setIconTint(getContext().getColorStateList(i18));
            setRippleColor(ColorStateList.valueOf(getContext().getColor(j.K0)));
            setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 0.5f));
            setStrokeColor(getContext().getColorStateList(j.d2));
            return;
        }
        if (i16 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        setBackgroundTintList(getContext().getColorStateList(j.W1));
        Context context17 = getContext();
        int i19 = j.k2;
        setTextColor(context17.getColorStateList(i19));
        setIconTint(getContext().getColorStateList(i19));
        setRippleColor(ColorStateList.valueOf(getContext().getColor(j.x1)));
        setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 0.5f));
        setStrokeColor(getContext().getColorStateList(j.e2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.kakao.talk.core.ui.widget.TdButton
    public void onRestoreInstanceState(Parcelable state) throws NoWhenBranchMatchedException {
        if (!(state instanceof TdRoundButtonSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        TdRoundButtonSavedState tdRoundButtonSavedState = (TdRoundButtonSavedState) state;
        super.onRestoreInstanceState(tdRoundButtonSavedState.getState());
        this.mColor = tdRoundButtonSavedState.getColor();
        this.mSize = tdRoundButtonSavedState.getSize();
        o(this.mColor);
        r(this.mSize);
    }

    @Override // com.kakao.talk.core.ui.widget.TdButton
    public Parcelable onSaveInstanceState() {
        return new TdRoundButtonSavedState(super.onSaveInstanceState(), this.mColor, this.mSize);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        setBackgroundTintList(getContext().getColorStateList(j.B2));
        setStrokeWidth((int) (Resources.getSystem().getDisplayMetrics().density * 1.0f));
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int i = m00.b.l;
        int iB = a2.B(themeManager, context, i, 0, (i.a) null, 12, (Object) null);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 50), iB});
        setTextColor(colorStateList);
        setIconTint(colorStateList);
        a2 themeManager2 = getThemeManager();
        Context context2 = getContext();
        Intrinsics.i(context2, "getContext(...)");
        int iB2 = a2.B(themeManager2, context2, i, 0, (i.a) null, 12, (Object) null);
        setStrokeColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB2, 14), c50.b.b(iB2, 20)}));
        a2 themeManager3 = getThemeManager();
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        setRippleColor(ColorStateList.valueOf(c50.b.b(a2.B(themeManager3, context3, i, 0, (i.a) null, 12, (Object) null), 8)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q() {
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int i = m00.b.l;
        int iB = a2.B(themeManager, context, i, 0, (i.a) null, 12, (Object) null);
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB, 50), iB});
        setTextColor(colorStateList);
        setIconTint(colorStateList);
        a2 themeManager2 = getThemeManager();
        Context context2 = getContext();
        Intrinsics.i(context2, "getContext(...)");
        int iB2 = a2.B(themeManager2, context2, i, 0, (i.a) null, 12, (Object) null);
        setBackgroundTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{c50.b.b(iB2, 4), c50.b.b(iB2, 10)}));
        a2 themeManager3 = getThemeManager();
        Context context3 = getContext();
        Intrinsics.i(context3, "getContext(...)");
        setRippleColor(ColorStateList.valueOf(c50.b.b(a2.B(themeManager3, context3, i, 0, (i.a) null, 12, (Object) null), 6)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void r(RoundButtonSize size) throws NoWhenBranchMatchedException {
        int i = a.a[size.ordinal()];
        if (i == 1) {
            setTextSize(14.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 13.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 5.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 13.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 36.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 36.0f));
            setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            return;
        }
        if (i == 2) {
            setTextSize(13.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 4.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 4.0f));
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 32.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 32.0f));
            setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            return;
        }
        if (i == 3) {
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 30.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 30.0f));
            setTextSize(12.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 3.5f), (int) (12 * Resources.getSystem().getDisplayMetrics().density), (int) (Resources.getSystem().getDisplayMetrics().density * 3.5f));
            setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 5.0f));
            return;
        }
        if (i == 4) {
            setTextSize(12.0f);
            setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 12.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 3.0f));
            setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 28.0f));
            setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 28.0f));
            setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 3.0f));
            return;
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        setTextSize(11.0f);
        setPadding((int) (Resources.getSystem().getDisplayMetrics().density * 10.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 2.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 10.0f), (int) (Resources.getSystem().getDisplayMetrics().density * 2.0f));
        setMinHeight((int) (Resources.getSystem().getDisplayMetrics().density * 25.0f));
        setMinimumHeight((int) (Resources.getSystem().getDisplayMetrics().density * 25.0f));
        setIconPadding((int) (Resources.getSystem().getDisplayMetrics().density * 3.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        int iB;
        int iB2;
        a2 themeManager = getThemeManager();
        Context context = getContext();
        Intrinsics.i(context, "getContext(...)");
        int i = m00.b.c;
        int iB3 = a2.B(themeManager, context, i, 0, (i.a) null, 12, (Object) null);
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
            a2 themeManager4 = getThemeManager();
            Context context4 = getContext();
            Intrinsics.i(context4, "getContext(...)");
            iB2 = c50.b.b(a2.B(themeManager4, context4, i, 0, (i.a) null, 12, (Object) null), 6);
        } else {
            a2 themeManager5 = getThemeManager();
            Context context5 = getContext();
            Intrinsics.i(context5, "getContext(...)");
            iB2 = a2.B(themeManager5, context5, m00.b.g, 0, (i.a) null, 12, (Object) null);
        }
        setRippleColor(ColorStateList.valueOf(iB2));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setColor(RoundButtonColor color) throws NoWhenBranchMatchedException {
        Intrinsics.j(color, "color");
        this.mColor = color;
        o(color);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setSize(RoundButtonSize size) throws NoWhenBranchMatchedException {
        Intrinsics.j(size, "size");
        this.mSize = size;
        r(size);
    }

    public /* synthetic */ TdRoundButton(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? c.B : i, (i3 & 8) != 0 ? l.h : i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TdRoundButton(Context context, AttributeSet attributeSet, int i, int i2) throws NoWhenBranchMatchedException {
        super(new d(context, i2), attributeSet, i, 0, 8, null);
        Intrinsics.j(context, "context");
        this.mColor = RoundButtonColor.Yellow;
        this.mSize = RoundButtonSize.Large;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.r0, i, i2);
        this.mColor = RoundButtonColor.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(q.s0, 0));
        this.mSize = RoundButtonSize.INSTANCE.a(typedArrayObtainStyledAttributes.getInt(q.t0, 0));
        typedArrayObtainStyledAttributes.recycle();
        setShapeAppearanceModel(getShapeAppearanceModel().v().p(k.m).m());
        o(this.mColor);
        r(this.mSize);
    }
}
