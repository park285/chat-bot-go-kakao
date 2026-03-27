package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.J;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Qy0.i;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.ArticleListItem;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import iq.EnumC2825b;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: ListContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("list")
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\bA\b\u0087\b\u0018\u0000 i2\u00020\u0001:\u0003jkiBw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013B{\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0012\u0010\u0017J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010!J\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010!J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010!J\r\u0010'\u001a\u00020\t¢\u0006\u0004\b'\u0010!J\u0010\u0010(\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010#J\u001a\u0010-\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b-\u0010.R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u00100\u0012\u0004\b4\u00105\u001a\u0004\b1\u0010#\"\u0004\b2\u00103R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u00107\u0012\u0004\b<\u00105\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010=\u0012\u0004\bB\u00105\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bH\u00105\u001a\u0004\bE\u0010)\"\u0004\bF\u0010GR*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u00105\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010Q\u0012\u0004\bT\u00105\u001a\u0004\bR\u0010SR(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bU\u0010Q\u0012\u0004\bW\u00105\u001a\u0004\bV\u0010SR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bX\u0010Q\u0012\u0004\bZ\u00105\u001a\u0004\bY\u0010SR$\u0010]\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b[\u0010Q\u0012\u0004\b\\\u00105R$\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b^\u0010Q\u0012\u0004\b_\u00105R$\u0010c\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\ba\u0010Q\u0012\u0004\bb\u00105R\u0019\u0010e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\bd\u0010SR\u0019\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\bf\u0010SR\u0019\u0010h\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\ba\u0010S¨\u0006l"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/ListContent;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "header", "buttonType", "", "listLayout", "", "rankable", "", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ArticleListItem;", "articleListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "<init>", "(ILcom/kakao/talk/bubble/leverage/model/component/Header;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/leverage/model/component/Header;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "w", "(Lcom/kakao/talk/bubble/leverage/model/content/ListContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()Z", "o", "()I", "t", "s", "u", "v", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "I", "q", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "d", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "p", "()Lcom/kakao/talk/bubble/leverage/model/component/Header;", "setHeader", "(Lcom/kakao/talk/bubble/leverage/model/component/Header;)V", "getHeader$annotations", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "f", "Ljava/lang/String;", "getListLayout", "setListLayout", "(Ljava/lang/String;)V", "getListLayout$annotations", "g", "Ljava/lang/Boolean;", "getRankable", "()Ljava/lang/Boolean;", "setRankable", "(Ljava/lang/Boolean;)V", "getRankable$annotations", "h", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "i", "getArticleListParam", "getArticleListParam$annotations", "j", "getButtonListParam", "getButtonListParam$annotations", "k", "getValidThumbnailList$annotations", "validThumbnailList", "l", "getValidButtonList$annotations", "validButtonList", "m", "getValidArticleList$annotations", "validArticleList", "r", "thumbnailList", "n", "buttonList", "articleList", "Companion", "WIDE_TYPE", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ListContent extends CarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    @JvmField
    public static final KSerializer<Object>[] o = {null, null, null, null, null, new f<>(ThumbnailListItem.a.a), new f<>(ArticleListItem.a.a), new f<>(ButtonListItem.a.a)};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Header header;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Integer buttonType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String listLayout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public Boolean rankable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<ThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<ArticleListItem> articleListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<ThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<ButtonListItem> validButtonList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List<ArticleListItem> validArticleList;

    /* JADX INFO: compiled from: ListContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/ListContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/ListContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ListContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ListContent.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/ListContent$WIDE_TYPE;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LIST1", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class WIDE_TYPE {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ WIDE_TYPE[] $VALUES;
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;

        @n("list1")
        public static final WIDE_TYPE LIST1 = new WIDE_TYPE("LIST1", 0, "list1");
        private final String value;

        /* JADX INFO: compiled from: ListContent.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/ListContent$WIDE_TYPE$Companion;", "", "<init>", "()V", "", "value", "", "a", "(Ljava/lang/String;)Z", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/ListContent$WIDE_TYPE;", "serializer", "()Lkotlinx/serialization/KSerializer;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final boolean a(String value) {
                WIDE_TYPE wide_type;
                WIDE_TYPE[] wide_typeArrValues = WIDE_TYPE.values();
                int length = wide_typeArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        wide_type = null;
                        break;
                    }
                    wide_type = wide_typeArrValues[i];
                    if (Intrinsics.e(wide_type.getValue(), value)) {
                        break;
                    }
                    i++;
                }
                return wide_type != null;
            }

            public final /* synthetic */ KSerializer b() {
                return (KSerializer) WIDE_TYPE.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<WIDE_TYPE> serializer() {
                return b();
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ WIDE_TYPE[] $values() {
            return new WIDE_TYPE[]{LIST1};
        }

        static {
            WIDE_TYPE[] wide_typeArr$values = $values();
            $VALUES = wide_typeArr$values;
            $ENTRIES = EnumEntriesKt.a(wide_typeArr$values);
            INSTANCE = new Companion(null);
            $cachedSerializer$delegate = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: Um.f
                public final Object invoke() {
                    return ListContent.WIDE_TYPE._init_$_anonymous_();
                }
            });
        }

        private WIDE_TYPE(String str, int i, String str2) {
            this.value = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return J.a("com.kakao.talk.bubble.leverage.model.content.ListContent.WIDE_TYPE", values(), new String[]{"list1"}, new Annotation[][]{null}, (Annotation[]) null);
        }

        public static EnumEntries<WIDE_TYPE> getEntries() {
            return $ENTRIES;
        }

        public static WIDE_TYPE valueOf(String str) {
            return (WIDE_TYPE) Enum.valueOf(WIDE_TYPE.class, str);
        }

        public static WIDE_TYPE[] values() {
            return (WIDE_TYPE[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    public ListContent() {
        this(0, (Header) null, (Integer) null, (String) null, (Boolean) null, (List) null, (List) null, (List) null, 255, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void w(ListContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = o;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.header != null) {
            output.z(serialDesc, 1, Header.a.a, self.header);
        }
        if (output.o(serialDesc, 2) || self.buttonType != null) {
            output.z(serialDesc, 2, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 3) || self.listLayout != null) {
            output.z(serialDesc, 3, Y0.a, self.listLayout);
        }
        if (output.o(serialDesc, 4) || self.rankable != null) {
            output.z(serialDesc, 4, i.a, self.rankable);
        }
        if (output.o(serialDesc, 5) || self.thumbnailListParam != null) {
            output.z(serialDesc, 5, pVarArr[5], self.thumbnailListParam);
        }
        if (output.o(serialDesc, 6) || self.articleListParam != null) {
            output.z(serialDesc, 6, pVarArr[6], self.articleListParam);
        }
        if (!output.o(serialDesc, 7) && self.buttonListParam == null) {
            return;
        }
        output.z(serialDesc, 7, pVarArr[7], self.buttonListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        boolean z = u() || v();
        n();
        List<ArticleListItem> listM = m();
        return z && (listM != null ? listM.isEmpty() ^ true : false);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListContent)) {
            return false;
        }
        ListContent listContent = (ListContent) other;
        return this.thumbnailCnt == listContent.thumbnailCnt && Intrinsics.e(this.header, listContent.header) && Intrinsics.e(this.buttonType, listContent.buttonType) && Intrinsics.e(this.listLayout, listContent.listLayout) && Intrinsics.e(this.rankable, listContent.rankable) && Intrinsics.e(this.thumbnailListParam, listContent.thumbnailListParam) && Intrinsics.e(this.articleListParam, listContent.articleListParam) && Intrinsics.e(this.buttonListParam, listContent.buttonListParam);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.thumbnailCnt) * 31;
        Header header = this.header;
        int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
        Integer num = this.buttonType;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.listLayout;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.rankable;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<ThumbnailListItem> list = this.thumbnailListParam;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<ArticleListItem> list2 = this.articleListParam;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ButtonListItem> list3 = this.buttonListParam;
        return iHashCode7 + (list3 != null ? list3.hashCode() : 0);
    }

    public final List<ArticleListItem> m() {
        if (this.validArticleList == null) {
            this.validArticleList = C1118q.y(this.articleListParam);
        }
        return this.validArticleList;
    }

    public final List<ButtonListItem> n() {
        if (this.validButtonList == null) {
            this.validButtonList = C1118q.y(this.buttonListParam);
        }
        return this.validButtonList;
    }

    public final int o() {
        Integer num = this.buttonType;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<ThumbnailListItem> r() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C1118q.y(this.thumbnailListParam);
        }
        return this.validThumbnailList;
    }

    public final boolean s() {
        return Intrinsics.e(this.listLayout, "BR");
    }

    public final boolean t() {
        return (Intrinsics.e(this.rankable, Boolean.TRUE) && !Intrinsics.e(this.listLayout, "BR")) || Intrinsics.e(this.listLayout, "RK");
    }

    public String toString() {
        return "ListContent(thumbnailCnt=" + this.thumbnailCnt + ", header=" + this.header + ", buttonType=" + this.buttonType + ", listLayout=" + this.listLayout + ", rankable=" + this.rankable + ", thumbnailListParam=" + this.thumbnailListParam + ", articleListParam=" + this.articleListParam + ", buttonListParam=" + this.buttonListParam + ")";
    }

    public final boolean u() {
        Header header = this.header;
        return header != null && header.f();
    }

    public final boolean v() {
        List<ThumbnailListItem> listR = r();
        return !(listR == null || listR.isEmpty());
    }

    public /* synthetic */ ListContent(int i, int i2, Header header, Integer num, String str, Boolean bool, List list, List list2, List list3, T0 t0) {
        super(i, t0);
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.header = null;
        } else {
            this.header = header;
        }
        if ((i & 4) == 0) {
            this.buttonType = null;
        } else {
            this.buttonType = num;
        }
        if ((i & 8) == 0) {
            this.listLayout = null;
        } else {
            this.listLayout = str;
        }
        if ((i & 16) == 0) {
            this.rankable = null;
        } else {
            this.rankable = bool;
        }
        if ((i & 32) == 0) {
            this.thumbnailListParam = null;
        } else {
            this.thumbnailListParam = list;
        }
        if ((i & 64) == 0) {
            this.articleListParam = null;
        } else {
            this.articleListParam = list2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list3;
        }
        this.validThumbnailList = null;
        this.validButtonList = null;
        this.validArticleList = null;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ ListContent(int r2, com.kakao.talk.bubble.leverage.model.component.Header r3, java.lang.Integer r4, java.lang.String r5, java.lang.Boolean r6, java.util.List r7, java.util.List r8, java.util.List r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L5
            r2 = 0
        L5:
            r11 = r10 & 2
            r0 = 0
            if (r11 == 0) goto Lb
            r3 = r0
        Lb:
            r11 = r10 & 4
            if (r11 == 0) goto L10
            r4 = r0
        L10:
            r11 = r10 & 8
            if (r11 == 0) goto L15
            r5 = r0
        L15:
            r11 = r10 & 16
            if (r11 == 0) goto L1a
            r6 = r0
        L1a:
            r11 = r10 & 32
            if (r11 == 0) goto L1f
            r7 = r0
        L1f:
            r11 = r10 & 64
            if (r11 == 0) goto L24
            r8 = r0
        L24:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L32
            r11 = r0
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L3b
        L32:
            r11 = r9
            r10 = r8
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L3b:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.leverage.model.content.ListContent.<init>(int, com.kakao.talk.bubble.leverage.model.component.Header, java.lang.Integer, java.lang.String, java.lang.Boolean, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public ListContent(int i, Header header, Integer num, String str, Boolean bool, List<ThumbnailListItem> list, List<ArticleListItem> list2, List<ButtonListItem> list3) {
        this.thumbnailCnt = i;
        this.header = header;
        this.buttonType = num;
        this.listLayout = str;
        this.rankable = bool;
        this.thumbnailListParam = list;
        this.articleListParam = list2;
        this.buttonListParam = list3;
    }
}
