package cn;

import Ry0.C2534m;
import android.content.Context;
import com.kakao.talk.bubble.alimtalk.AlimtalkType;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCatalogContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCommerceContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusListContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusQuizContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusUnknownContent;
import com.kakao.talk.bubble.plusleverage.view.content.o;
import com.kakao.talk.bubble.plusleverage.view.content.p;
import com.kakao.talk.bubble.plusleverage.view.content.r;
import iy0.s;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zf.Q;
import zf.p1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: cn.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusLeverageType.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R!\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cj\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+¨\u0006,"}, d2 = {"Lcn/a;", "", "", "type", "Ljava/lang/Class;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "itemClass", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Class;)V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "attachment", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "getViewItem$app_realRelease", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "getViewItem", "leverageAttachment", "", "isValidItem", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)Z", "getMessage", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)Ljava/lang/String;", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Ljava/lang/Class;", "getItemClass", "()Ljava/lang/Class;", "Companion", "e", "FEED", "LIST", "COMMERCE", "CAROUSEL", "QUIZ", "CATALOG", "UPDATE", "ILLEGAL", "OMIT", "LOCK", "COVER_AGE", "HIDDEN", "HIDDEN_APPROVAL", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EnumC1821a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1821a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final Class<? extends PlusContent> itemClass;
    private final String type;
    public static final EnumC1821a FEED = new EnumC1821a("FEED", 0) { // from class: cn.a.f
        {
            Class<PlusFeedContent> cls = PlusFeedContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "feed";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.k(context, attachment);
        }
    };
    public static final EnumC1821a LIST = new EnumC1821a("LIST", 1) { // from class: cn.a.j
        {
            Class<PlusListContent> cls = PlusListContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "list";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new o(context, attachment);
        }
    };
    public static final EnumC1821a COMMERCE = new EnumC1821a("COMMERCE", 2) { // from class: cn.a.c
        {
            Class<PlusCommerceContent> cls = PlusCommerceContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "commerce";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.h(context, attachment);
        }
    };
    public static final EnumC1821a CAROUSEL = new EnumC1821a("CAROUSEL", 3) { // from class: cn.a.a
        {
            Class<PlusCarouselContent> cls = PlusCarouselContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "carousel";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.f(context, attachment);
        }
    };
    public static final EnumC1821a QUIZ = new EnumC1821a("QUIZ", 4) { // from class: cn.a.m
        {
            Class<PlusQuizContent> cls = PlusQuizContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "quiz";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new r(context, attachment);
        }
    };
    public static final EnumC1821a CATALOG = new EnumC1821a("CATALOG", 5) { // from class: cn.a.b
        {
            Class<PlusCatalogContent> cls = PlusCatalogContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "catalog";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.g(context, attachment);
        }
    };
    public static final EnumC1821a UPDATE = new EnumC1821a("UPDATE", 6) { // from class: cn.a.n
        {
            Class<PlusUnknownContent> cls = PlusUnknownContent.class;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "update";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.j(context, attachment);
        }
    };
    public static final EnumC1821a ILLEGAL = new EnumC1821a("ILLEGAL", 7) { // from class: cn.a.i
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "illegal";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.j(context, attachment);
        }
    };
    public static final EnumC1821a OMIT = new EnumC1821a("OMIT", 8) { // from class: cn.a.l
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "omit";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.j(context, attachment);
        }
    };
    public static final EnumC1821a LOCK = new EnumC1821a("LOCK", 9) { // from class: cn.a.k
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "lock";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new p(context, attachment);
        }
    };
    public static final EnumC1821a COVER_AGE = new EnumC1821a("COVER_AGE", 10) { // from class: cn.a.d
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "cover_age";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.i(context, attachment);
        }
    };
    public static final EnumC1821a HIDDEN = new EnumC1821a("HIDDEN", 11) { // from class: cn.a.g
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hidden";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.m(context, attachment);
        }
    };
    public static final EnumC1821a HIDDEN_APPROVAL = new EnumC1821a("HIDDEN_APPROVAL", 12) { // from class: cn.a.h
        {
            Class cls = null;
            DefaultConstructorMarker defaultConstructorMarker = null;
            String str = "hiddenApproval";
        }

        @Override // cn.EnumC1821a
        public com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(attachment, "attachment");
            return new com.kakao.talk.bubble.plusleverage.view.content.l(context, attachment);
        }
    };

    /* JADX INFO: renamed from: cn.a$e, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusLeverageType.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcn/a$e;", "", "<init>", "()V", "", "tagType", "Ljava/lang/Class;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "a", "(Ljava/lang/String;)Ljava/lang/Class;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "Lcn/a;", "c", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)Lcn/a;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "b", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "d", "(Ljava/lang/String;)Lcn/a;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {

        /* JADX INFO: renamed from: cn.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlusLeverageType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0222a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Q.values().length];
                try {
                    iArr[Q.ALIM_TALK_HIDDEN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Q.ALIM_TALK_HIDDEN_APPROVAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Class<? extends PlusContent> a(String tagType) {
            return d(tagType).getItemClass();
        }

        @JvmStatic
        public final com.kakao.talk.bubble.plusleverage.view.content.n b(Context context, PlusLeverageAttachment leverageAttachment) {
            Intrinsics.j(context, "context");
            Intrinsics.j(leverageAttachment, "leverageAttachment");
            return c(leverageAttachment.getLeverageInfo()).getViewItem$app_realRelease(context, leverageAttachment);
        }

        @JvmStatic
        public final EnumC1821a c(PlusLeverageInfo leverageInfo) {
            if (leverageInfo != null) {
                if (leverageInfo.K() && p1.a.J().isLocked() && C2534m.f(leverageInfo)) {
                    return EnumC1821a.LOCK;
                }
                if (leverageInfo.C() && p1.a.H().isNeedCover() && C2534m.f(leverageInfo)) {
                    return EnumC1821a.COVER_AGE;
                }
                if (leverageInfo.D()) {
                    int i = C0222a.a[AlimtalkType.INSTANCE.b(leverageInfo.N()).ordinal()];
                    if (i == 1) {
                        return EnumC1821a.HIDDEN;
                    }
                    if (i == 2) {
                        return EnumC1821a.HIDDEN_APPROVAL;
                    }
                }
            }
            return d(leverageInfo != null ? leverageInfo.getSubType() : null);
        }

        public final EnumC1821a d(String tagType) {
            Object next;
            Iterator it = EnumC1821a.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.J(tagType, ((EnumC1821a) next).getType(), true)) {
                    break;
                }
            }
            EnumC1821a enumC1821a = (EnumC1821a) next;
            return enumC1821a == null ? EnumC1821a.UPDATE : enumC1821a;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ EnumC1821a[] $values() {
        return new EnumC1821a[]{FEED, LIST, COMMERCE, CAROUSEL, QUIZ, CATALOG, UPDATE, ILLEGAL, OMIT, LOCK, COVER_AGE, HIDDEN, HIDDEN_APPROVAL};
    }

    static {
        EnumC1821a[] enumC1821aArr$values = $values();
        $VALUES = enumC1821aArr$values;
        $ENTRIES = EnumEntriesKt.a(enumC1821aArr$values);
        INSTANCE = new Companion(null);
    }

    public /* synthetic */ EnumC1821a(String str, int i2, String str2, Class cls, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, str2, cls);
    }

    public static EnumEntries<EnumC1821a> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final com.kakao.talk.bubble.plusleverage.view.content.n getItem(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        return INSTANCE.b(context, plusLeverageAttachment);
    }

    @JvmStatic
    public static final EnumC1821a getType(PlusLeverageInfo plusLeverageInfo) {
        return INSTANCE.c(plusLeverageInfo);
    }

    public static EnumC1821a valueOf(String str) {
        return (EnumC1821a) Enum.valueOf(EnumC1821a.class, str);
    }

    public static EnumC1821a[] values() {
        return (EnumC1821a[]) $VALUES.clone();
    }

    public final Class<? extends PlusContent> getItemClass() {
        return this.itemClass;
    }

    public final String getMessage(PlusLeverageAttachment leverageAttachment) {
        PlusContent plusContentC;
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        try {
            PlusLeverageInfo plusLeverageInfoD = leverageAttachment.getLeverageInfo();
            if (plusLeverageInfoD != null && plusLeverageInfoD.R() && this.itemClass != null && (plusContentC = leverageAttachment.getContent()) != null) {
                return plusContentC.d();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public abstract com.kakao.talk.bubble.plusleverage.view.content.n getViewItem$app_realRelease(Context context, PlusLeverageAttachment attachment);

    public final boolean isValidItem(PlusLeverageAttachment leverageAttachment) {
        PlusContent plusContentC;
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        try {
            PlusLeverageInfo plusLeverageInfoD = leverageAttachment.getLeverageInfo();
            if (plusLeverageInfoD != null && plusLeverageInfoD.R() && this.itemClass != null && (plusContentC = leverageAttachment.getContent()) != null) {
                return plusContentC.e();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private EnumC1821a(String str, int i2, String str2, Class cls) {
        this.type = str2;
        this.itemClass = cls;
    }

    public final String getType() {
        return this.type;
    }
}
