package com.kakao.talk.bubble.plusleverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Qy0.i;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusArticleListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import iq.EnumC2825b;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusListContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("list")
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bG\b\u0007\u0018\u0000 g2\u00020\u0001:\u0003higBw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013B«\u0001\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0012\u0010\u001dJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010'J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010'J\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010'J\r\u0010-\u001a\u00020\t¢\u0006\u0004\b-\u0010'R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010/\u0012\u0004\b3\u00104\u001a\u0004\b0\u0010)\"\u0004\b1\u00102R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b;\u00104\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010<\u0012\u0004\bA\u00104\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010C\u0012\u0004\bH\u00104\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bI\u0010J\u0012\u0004\bO\u00104\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bP\u0010Q\u0012\u0004\bT\u00104\u001a\u0004\bR\u0010SR(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bU\u0010Q\u0012\u0004\bW\u00104\u001a\u0004\bV\u0010SR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bX\u0010Q\u0012\u0004\bZ\u00104\u001a\u0004\bY\u0010SR0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b[\u0010Q\u0012\u0004\b_\u00104\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010^R0\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b`\u0010Q\u0012\u0004\bc\u00104\u001a\u0004\ba\u0010S\"\u0004\bb\u0010^R0\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bd\u0010Q\u0012\u0004\bf\u00104\u001a\u0004\bd\u0010S\"\u0004\be\u0010^R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010QR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010QR\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010Q¨\u0006j"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "header", "buttonType", "", "listLayout", "", "rankable", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusArticleListItem;", "articleListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "<init>", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "thumbnailList", "buttonList", "articleList", "validArticleList", "validButtonList", "validThumbnailList", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "w", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()Z", "o", "()I", "t", "s", "u", "v", "c", "I", "q", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "d", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "p", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "setHeader", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;)V", "getHeader$annotations", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "f", "Ljava/lang/String;", "getListLayout", "()Ljava/lang/String;", "setListLayout", "(Ljava/lang/String;)V", "getListLayout$annotations", "g", "Ljava/lang/Boolean;", "getRankable", "()Ljava/lang/Boolean;", "setRankable", "(Ljava/lang/Boolean;)V", "getRankable$annotations", "h", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "i", "getArticleListParam", "getArticleListParam$annotations", "j", "getButtonListParam", "getButtonListParam$annotations", "k", "r", "setThumbnailList", "(Ljava/util/List;)V", "getThumbnailList$annotations", "l", "n", "setButtonList", "getButtonList$annotations", "m", "setArticleList", "getArticleList$annotations", "Companion", "b", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusListContent extends PlusCarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    @JvmField
    public static final KSerializer<Object>[] r;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusHeader header;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Integer buttonType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String listLayout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Boolean rankable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final List<PlusArticleListItem> articleListParam;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public List<PlusArticleListItem> articleList;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public List<PlusArticleListItem> validArticleList;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> validThumbnailList;

    /* JADX INFO: compiled from: PlusListContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusListContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PlusListContent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent$b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "a", "LIST1", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final b LIST1 = new b("LIST1", 0, "list1");
        private final String value;

        /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.model.content.PlusListContent$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: PlusListContent.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusListContent$b$a;", "", "<init>", "()V", "", "value", "", "a", "(Ljava/lang/String;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final boolean a(String value) {
                Object next;
                Iterator it = b.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.e(((b) next).getValue(), value)) {
                        break;
                    }
                }
                return next != null;
            }

            public Companion() {
            }
        }

        private static final /* synthetic */ b[] $values() {
            return new b[]{LIST1};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
            INSTANCE = new Companion(null);
        }

        private b(String str, int i, String str2) {
            this.value = str2;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final String getValue() {
            return this.value;
        }
    }

    static {
        PlusThumbnailListItem.a aVar = PlusThumbnailListItem.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        PlusButtonListItem.a aVar2 = PlusButtonListItem.a.a;
        KSerializer<Object> fVar2 = new f<>(aVar2);
        PlusArticleListItem.a aVar3 = PlusArticleListItem.a.a;
        r = new KSerializer[]{null, null, null, null, null, fVar, fVar2, new f<>(aVar3), new f<>(aVar3), new f<>(aVar2), new f<>(aVar)};
    }

    public PlusListContent() {
        this(0, null, null, null, null, null, null, null, 255, null);
    }

    @JvmStatic
    public static final /* synthetic */ void w(PlusListContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = r;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.header != null) {
            output.z(serialDesc, 1, PlusHeader.a.a, self.header);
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
        if (output.o(serialDesc, 5) || !Intrinsics.e(self.r(), self.thumbnailListParam)) {
            output.z(serialDesc, 5, pVarArr[5], self.r());
        }
        if (output.o(serialDesc, 6) || !Intrinsics.e(self.n(), self.buttonListParam)) {
            output.z(serialDesc, 6, pVarArr[6], self.n());
        }
        if (output.o(serialDesc, 7) || !Intrinsics.e(self.m(), self.articleListParam)) {
            output.z(serialDesc, 7, pVarArr[7], self.m());
        }
        if (output.o(serialDesc, 8) || self.validArticleList != null) {
            output.z(serialDesc, 8, pVarArr[8], self.validArticleList);
        }
        if (output.o(serialDesc, 9) || self.validButtonList != null) {
            output.z(serialDesc, 9, pVarArr[9], self.validButtonList);
        }
        if (!output.o(serialDesc, 10) && self.validThumbnailList == null) {
            return;
        }
        output.z(serialDesc, 10, pVarArr[10], self.validThumbnailList);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        boolean z = u() || v();
        n();
        List<PlusArticleListItem> listM = m();
        return z && (listM != null && (listM.isEmpty() ^ true));
    }

    public final List<PlusArticleListItem> m() {
        if (this.validArticleList == null) {
            this.validArticleList = C2534m.p(this.articleList);
        }
        return this.validArticleList;
    }

    public final List<PlusButtonListItem> n() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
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
    public final PlusHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<PlusThumbnailListItem> r() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C2534m.p(this.thumbnailList);
        }
        return this.validThumbnailList;
    }

    public final boolean s() {
        return Intrinsics.e(this.listLayout, "BR");
    }

    public final boolean t() {
        return (Intrinsics.e(this.rankable, Boolean.TRUE) && !Intrinsics.e(this.listLayout, "BR")) || Intrinsics.e(this.listLayout, "RK");
    }

    public final boolean u() {
        PlusHeader plusHeader = this.header;
        return plusHeader != null && plusHeader.isValid();
    }

    public final boolean v() {
        List<PlusThumbnailListItem> listR = r();
        return !(listR == null || listR.isEmpty());
    }

    public /* synthetic */ PlusListContent(int i, int i2, PlusHeader plusHeader, Integer num, String str, Boolean bool, List list, List list2, List list3, List list4, List list5, List list6, T0 t0) {
        super(i, t0);
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.header = null;
        } else {
            this.header = plusHeader;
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
        this.thumbnailListParam = null;
        this.articleListParam = null;
        this.buttonListParam = null;
        if ((i & 32) == 0) {
            this.thumbnailList = null;
        } else {
            this.thumbnailList = list;
        }
        if ((i & 64) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list2;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.articleList = null;
        } else {
            this.articleList = list3;
        }
        if ((i & 256) == 0) {
            this.validArticleList = null;
        } else {
            this.validArticleList = list4;
        }
        if ((i & 512) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list5;
        }
        if ((i & 1024) == 0) {
            this.validThumbnailList = null;
        } else {
            this.validThumbnailList = list6;
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ PlusListContent(int r2, com.kakao.talk.bubble.plusleverage.model.component.PlusHeader r3, java.lang.Integer r4, java.lang.String r5, java.lang.Boolean r6, java.util.List r7, java.util.List r8, java.util.List r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.model.content.PlusListContent.<init>(int, com.kakao.talk.bubble.plusleverage.model.component.PlusHeader, java.lang.Integer, java.lang.String, java.lang.Boolean, java.util.List, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public PlusListContent(int i, PlusHeader plusHeader, Integer num, String str, Boolean bool, List<PlusThumbnailListItem> list, List<PlusArticleListItem> list2, List<PlusButtonListItem> list3) {
        this.thumbnailCnt = i;
        this.header = plusHeader;
        this.buttonType = num;
        this.listLayout = str;
        this.rankable = bool;
        this.thumbnailListParam = list;
        this.articleListParam = list2;
        this.buttonListParam = list3;
        this.thumbnailList = list;
        this.buttonList = list3;
        this.articleList = list2;
    }
}
