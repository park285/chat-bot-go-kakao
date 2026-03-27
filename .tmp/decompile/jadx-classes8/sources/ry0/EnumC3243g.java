package ry0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nr.C3008f;
import nr.v;
import nr.w;
import nr.x;
import ry0.AbstractC3242f;
import ry0.C3245i;
import ry0.C3247k;
import ry0.C3249m;
import ry0.C3251o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: sr.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogListItemType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lsr/g;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "Landroid/view/ViewGroup;", "parent", "Landroid/content/Context;", "context", "Lsr/f$a;", "Lsr/f;", "createViewHolder", "(Landroid/view/ViewGroup;Landroid/content/Context;)Lsr/f$a;", "I", "getValue", "()I", "Item", "Section", "Melon", "Drawer", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EnumC3243g {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC3243g[] $VALUES;
    private final int value;
    public static final EnumC3243g Item = new EnumC3243g("Item", 0) { // from class: sr.g.b
        {
            int i = 0;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ry0.EnumC3243g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3247k.a createViewHolder(ViewGroup parent, Context context) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(context, "context");
            v vVarC = v.c(LayoutInflater.from(context), parent, false);
            Intrinsics.i(vVarC, "inflate(...)");
            return new C3247k.a(context, vVarC);
        }
    };
    public static final EnumC3243g Section = new EnumC3243g("Section", 1) { // from class: sr.g.d
        {
            int i = 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ry0.EnumC3243g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3251o.a createViewHolder(ViewGroup parent, Context context) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(context, "context");
            x xVarD = x.d(LayoutInflater.from(context), parent, false);
            Intrinsics.i(xVarD, "inflate(...)");
            return new C3251o.a(context, xVarD);
        }
    };
    public static final EnumC3243g Melon = new EnumC3243g("Melon", 2) { // from class: sr.g.c
        {
            int i = 2;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ry0.EnumC3243g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3249m.a createViewHolder(ViewGroup parent, Context context) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(context, "context");
            w wVarC = w.c(LayoutInflater.from(context), parent, false);
            Intrinsics.i(wVarC, "inflate(...)");
            return new C3249m.a(context, wVarC);
        }
    };
    public static final EnumC3243g Drawer = new EnumC3243g("Drawer", 3) { // from class: sr.g.a
        {
            int i = 3;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // ry0.EnumC3243g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C3245i.a createViewHolder(ViewGroup parent, Context context) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(context, "context");
            C3008f c3008fC = C3008f.c(LayoutInflater.from(context), parent, false);
            Intrinsics.i(c3008fC, "inflate(...)");
            return new C3245i.a(context, c3008fC);
        }
    };

    private static final /* synthetic */ EnumC3243g[] $values() {
        return new EnumC3243g[]{Item, Section, Melon, Drawer};
    }

    static {
        EnumC3243g[] enumC3243gArr$values = $values();
        $VALUES = enumC3243gArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC3243gArr$values);
    }

    public /* synthetic */ EnumC3243g(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2);
    }

    public static EnumEntries<EnumC3243g> getEntries() {
        return $ENTRIES;
    }

    public static EnumC3243g valueOf(String str) {
        return (EnumC3243g) Enum.valueOf(EnumC3243g.class, str);
    }

    public static EnumC3243g[] values() {
        return (EnumC3243g[]) $VALUES.clone();
    }

    public abstract AbstractC3242f.a<? extends AbstractC3242f> createViewHolder(ViewGroup parent, Context context);

    public final int getValue() {
        return this.value;
    }

    private EnumC3243g(String str, int i, int i2) {
        this.value = i2;
    }
}
