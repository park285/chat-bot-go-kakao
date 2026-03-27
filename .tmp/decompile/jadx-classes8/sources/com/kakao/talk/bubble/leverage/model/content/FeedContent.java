package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Header;
import com.kakao.talk.bubble.leverage.model.component.ImageTitle;
import com.kakao.talk.bubble.leverage.model.component.ItemList;
import com.kakao.talk.bubble.leverage.model.component.ItemListSummary;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.Social;
import com.kakao.talk.bubble.leverage.model.component.TextAlignment;
import com.kakao.talk.bubble.leverage.model.component.TextItem;
import com.kakao.talk.bubble.leverage.model.component.Thumbnail;
import com.kakao.talk.bubble.leverage.model.component.ThumbnailListItem;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: FeedContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("feed")
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\bU\b\u0087\b\u0018\u0000 \u008f\u00012\u00020\u0001:\u0004\u0090\u0001\u008f\u0001B¹\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0013¢\u0006\u0004\b\u001c\u0010\u001dB³\u0001\b\u0010\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0013\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001c\u0010!J'\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020*H\u0016¢\u0006\u0004\b3\u0010,J\u001f\u00106\u001a\u00020\u00022\u0006\u00104\u001a\u00020-2\b\b\u0002\u00105\u001a\u00020\u0002¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0002¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020-HÖ\u0001¢\u0006\u0004\b:\u0010/J\u0010\u0010;\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b;\u00109J\u001a\u0010>\u001a\u00020*2\b\u0010=\u001a\u0004\u0018\u00010<HÖ\u0003¢\u0006\u0004\b>\u0010?R(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010A\u0012\u0004\bE\u0010F\u001a\u0004\bB\u00109\"\u0004\bC\u0010DR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b.\u0010G\u0012\u0004\bL\u0010F\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010M\u0012\u0004\bR\u0010F\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010F\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bZ\u0010[\u0012\u0004\b`\u0010F\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010a\u0012\u0004\bd\u0010F\u001a\u0004\bb\u0010cR\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010e\u0012\u0004\bh\u0010F\u001a\u0004\bf\u0010gR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bi\u0010j\u0012\u0004\bm\u0010F\u001a\u0004\bk\u0010lR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bn\u0010o\u0012\u0004\br\u0010F\u001a\u0004\bp\u0010qR(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bs\u0010t\u0012\u0004\bw\u0010F\u001a\u0004\bu\u0010vR(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010t\u0012\u0004\by\u0010F\u001a\u0004\bx\u0010vR(\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bz\u0010t\u0012\u0004\b|\u0010F\u001a\u0004\b{\u0010vR(\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b}\u0010t\u0012\u0004\b\u007f\u0010F\u001a\u0004\b~\u0010vR&\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\b8\u0010t\u0012\u0005\b\u0080\u0001\u0010FR&\u0010\u0083\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bp\u0010t\u0012\u0005\b\u0082\u0001\u0010FR&\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\r\n\u0004\bf\u0010t\u0012\u0005\b\u0084\u0001\u0010FR'\u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010t\u0012\u0005\b\u0087\u0001\u0010FR\u001b\u0010\u0089\u0001\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010vR\u001b\u0010\u008b\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010vR\u001a\u0010\u008c\u0001\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b}\u0010vR\u001b\u0010\u008e\u0001\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00138F¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010v¨\u0006\u0091\u0001"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;", "Lcom/kakao/talk/bubble/leverage/model/content/CarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "textItem", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "profile", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "social", "buttonType", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "imageTitle", "Lcom/kakao/talk/bubble/leverage/model/component/ItemListSummary;", "itemListSummary", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "header", "", "Lcom/kakao/talk/bubble/leverage/model/component/ThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "Lcom/kakao/talk/bubble/leverage/model/component/ItemList;", "itemListParam", "Lcom/kakao/talk/bubble/leverage/model/component/TextAlignment;", "textAlignListParam", "<init>", "(ILcom/kakao/talk/bubble/leverage/model/component/TextItem;Lcom/kakao/talk/bubble/leverage/model/component/Profile;Lcom/kakao/talk/bubble/leverage/model/component/Social;Ljava/lang/Integer;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;Lcom/kakao/talk/bubble/leverage/model/component/ItemListSummary;Lcom/kakao/talk/bubble/leverage/model/component/Header;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/leverage/model/component/TextItem;Lcom/kakao/talk/bubble/leverage/model/component/Profile;Lcom/kakao/talk/bubble/leverage/model/component/Social;Ljava/lang/Integer;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;Lcom/kakao/talk/bubble/leverage/model/component/ItemListSummary;Lcom/kakao/talk/bubble/leverage/model/component/Header;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "B", "(Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "", "h", "()F", "i", "type", "default", "m", "(Ljava/lang/String;I)I", "p", "()I", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "I", "z", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "y", "()Lcom/kakao/talk/bubble/leverage/model/component/TextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/leverage/model/component/TextItem;)V", "getTextItem$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "v", "()Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "setProfile", "(Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "getProfile$annotations", "f", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "w", "()Lcom/kakao/talk/bubble/leverage/model/component/Social;", "setSocial", "(Lcom/kakao/talk/bubble/leverage/model/component/Social;)V", "getSocial$annotations", "g", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "u", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "getLink$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "r", "()Lcom/kakao/talk/bubble/leverage/model/component/ImageTitle;", "getImageTitle$annotations", "j", "Lcom/kakao/talk/bubble/leverage/model/component/ItemListSummary;", "t", "()Lcom/kakao/talk/bubble/leverage/model/component/ItemListSummary;", "getItemListSummary$annotations", "k", "Lcom/kakao/talk/bubble/leverage/model/component/Header;", "q", "()Lcom/kakao/talk/bubble/leverage/model/component/Header;", "getHeader$annotations", "l", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "getButtonListParam", "getButtonListParam$annotations", "n", "getItemListParam", "getItemListParam$annotations", "o", "getTextAlignListParam", "getTextAlignListParam$annotations", "getValidItemList$annotations", "validItemList", "getValidThumbnailList$annotations", "validThumbnailList", "getValidButtonList$annotations", "validButtonList", "s", "getValidTextAlignList$annotations", "validTextAlignList", "itemList", "A", "thumbnailList", "buttonList", "x", "textAlignList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final /* data */ class FeedContent extends CarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int t = 8;

    @JvmField
    public static final KSerializer<Object>[] u = {null, null, null, null, null, null, null, null, null, new f<>(ThumbnailListItem.a.a), new f<>(ButtonListItem.a.a), new f<>(ItemList.a.a), new f<>(TextAlignment.a.a)};

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public TextItem textItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Profile profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public Social social;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public Integer buttonType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Link link;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final ImageTitle imageTitle;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final ItemListSummary itemListSummary;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Header header;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final List<ThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final List<ItemList> itemListParam;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final List<TextAlignment> textAlignListParam;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public List<ItemList> validItemList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public List<ThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List<ButtonListItem> validButtonList;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public List<TextAlignment> validTextAlignList;

    /* JADX INFO: compiled from: FeedContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/FeedContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/FeedContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<FeedContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FeedContent() {
        this(0, (TextItem) null, (Profile) null, (Social) null, (Integer) null, (Link) null, (ImageTitle) null, (ItemListSummary) null, (Header) null, (List) null, (List) null, (List) null, (List) null, 8191, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void B(FeedContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = u;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, TextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.profile != null) {
            output.z(serialDesc, 2, Profile.a.a, self.profile);
        }
        if (output.o(serialDesc, 3) || self.social != null) {
            output.z(serialDesc, 3, Social.a.a, self.social);
        }
        if (output.o(serialDesc, 4) || self.buttonType != null) {
            output.z(serialDesc, 4, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 5) || self.link != null) {
            output.z(serialDesc, 5, Link.a.a, self.link);
        }
        if (output.o(serialDesc, 6) || self.imageTitle != null) {
            output.z(serialDesc, 6, ImageTitle.a.a, self.imageTitle);
        }
        if (output.o(serialDesc, 7) || self.itemListSummary != null) {
            output.z(serialDesc, 7, ItemListSummary.a.a, self.itemListSummary);
        }
        if (output.o(serialDesc, 8) || self.header != null) {
            output.z(serialDesc, 8, Header.a.a, self.header);
        }
        if (output.o(serialDesc, 9) || self.thumbnailListParam != null) {
            output.z(serialDesc, 9, pVarArr[9], self.thumbnailListParam);
        }
        if (output.o(serialDesc, 10) || self.buttonListParam != null) {
            output.z(serialDesc, 10, pVarArr[10], self.buttonListParam);
        }
        if (output.o(serialDesc, 11) || self.itemListParam != null) {
            output.z(serialDesc, 11, pVarArr[11], self.itemListParam);
        }
        if (!output.o(serialDesc, 12) && self.textAlignListParam == null) {
            return;
        }
        output.z(serialDesc, 12, pVarArr[12], self.textAlignListParam);
    }

    public static /* synthetic */ int n(FeedContent feedContent, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8388611;
        }
        return feedContent.m(str, i);
    }

    public final List<ThumbnailListItem> A() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C1118q.y(this.thumbnailListParam);
        }
        return this.validThumbnailList;
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public String d() {
        TextItem textItem = this.textItem;
        if (textItem == null || !textItem.isValid()) {
            return null;
        }
        String strD = textItem.d();
        String strD2 = (strD == null || StringsKt__StringsKt.z0(strD)) ? "" : textItem.d();
        String strA = textItem.a();
        if (strA == null || StringsKt__StringsKt.z0(strA)) {
            return strD2;
        }
        if (strD2 != null && !StringsKt__StringsKt.z0(strD2)) {
            strD2 = strD2 + "\n\n";
        }
        return strD2 + textItem.a();
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        TextItem textItem = this.textItem;
        boolean zIsValid = textItem != null ? textItem.isValid() : false;
        o();
        boolean z = A() != null ? !r2.isEmpty() : false;
        ImageTitle imageTitle = this.imageTitle;
        boolean zIsValid2 = imageTitle != null ? imageTitle.isValid() : false;
        boolean z2 = s() != null ? !r5.isEmpty() : false;
        Header header = this.header;
        boolean zF = header != null ? header.f() : false;
        Profile profile = this.profile;
        boolean zIsValid3 = profile != null ? profile.isValid() : false;
        Social social = this.social;
        return zIsValid || z || zIsValid2 || z2 || zF || zIsValid3 || (social != null ? social.isValid() : false);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeedContent)) {
            return false;
        }
        FeedContent feedContent = (FeedContent) other;
        return this.thumbnailCnt == feedContent.thumbnailCnt && Intrinsics.e(this.textItem, feedContent.textItem) && Intrinsics.e(this.profile, feedContent.profile) && Intrinsics.e(this.social, feedContent.social) && Intrinsics.e(this.buttonType, feedContent.buttonType) && Intrinsics.e(this.link, feedContent.link) && Intrinsics.e(this.imageTitle, feedContent.imageTitle) && Intrinsics.e(this.itemListSummary, feedContent.itemListSummary) && Intrinsics.e(this.header, feedContent.header) && Intrinsics.e(this.thumbnailListParam, feedContent.thumbnailListParam) && Intrinsics.e(this.buttonListParam, feedContent.buttonListParam) && Intrinsics.e(this.itemListParam, feedContent.itemListParam) && Intrinsics.e(this.textAlignListParam, feedContent.textAlignListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.content.CarouselChildContent
    public float h() {
        Thumbnail thumbnail;
        List<ThumbnailListItem> listA = A();
        if (listA == null || listA.isEmpty()) {
            return Float.MAX_VALUE;
        }
        List<ThumbnailListItem> listA2 = A();
        if (listA2 != null && !listA2.isEmpty() && (thumbnail = listA2.get(0).getThumbnail()) != null) {
            if (thumbnail.g()) {
                return 1.0f;
            }
            if (thumbnail.getHeight() != 0) {
                return thumbnail.getWidth() / thumbnail.getHeight();
            }
        }
        return super.h();
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.thumbnailCnt) * 31;
        TextItem textItem = this.textItem;
        int iHashCode2 = (iHashCode + (textItem == null ? 0 : textItem.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode3 = (iHashCode2 + (profile == null ? 0 : profile.hashCode())) * 31;
        Social social = this.social;
        int iHashCode4 = (iHashCode3 + (social == null ? 0 : social.hashCode())) * 31;
        Integer num = this.buttonType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Link link = this.link;
        int iHashCode6 = (iHashCode5 + (link == null ? 0 : link.hashCode())) * 31;
        ImageTitle imageTitle = this.imageTitle;
        int iHashCode7 = (iHashCode6 + (imageTitle == null ? 0 : imageTitle.hashCode())) * 31;
        ItemListSummary itemListSummary = this.itemListSummary;
        int iHashCode8 = (iHashCode7 + (itemListSummary == null ? 0 : itemListSummary.hashCode())) * 31;
        Header header = this.header;
        int iHashCode9 = (iHashCode8 + (header == null ? 0 : header.hashCode())) * 31;
        List<ThumbnailListItem> list = this.thumbnailListParam;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        List<ButtonListItem> list2 = this.buttonListParam;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ItemList> list3 = this.itemListParam;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<TextAlignment> list4 = this.textAlignListParam;
        return iHashCode12 + (list4 != null ? list4.hashCode() : 0);
    }

    @Override // com.kakao.talk.bubble.leverage.model.content.CarouselChildContent
    public boolean i() {
        List<ThumbnailListItem> listA = A();
        if (listA == null) {
            return false;
        }
        List<ThumbnailListItem> list = listA;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ThumbnailListItem) it.next()).getThumbnail());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Thumbnail thumbnail = (Thumbnail) obj;
            if (thumbnail != null && thumbnail.g()) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        return true;
    }

    public final int m(String type, int i) {
        Object next;
        String align;
        Intrinsics.j(type, "type");
        List<TextAlignment> listX = x();
        if (listX != null) {
            Iterator<T> it = listX.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                TextAlignment textAlignment = (TextAlignment) next;
                if (textAlignment.isValid() && Intrinsics.e(textAlignment.getType(), type)) {
                    break;
                }
            }
            TextAlignment textAlignment2 = (TextAlignment) next;
            if (textAlignment2 != null && (align = textAlignment2.getAlign()) != null) {
                int iHashCode = align.hashCode();
                if (iHashCode != -1364013995) {
                    if (iHashCode != 3317767) {
                        if (iHashCode == 108511772 && align.equals("right")) {
                            return 8388613;
                        }
                    } else if (align.equals("left")) {
                        return 8388611;
                    }
                } else if (align.equals("center")) {
                    return 17;
                }
            }
        }
        return i;
    }

    public final List<ButtonListItem> o() {
        if (this.validButtonList == null) {
            this.validButtonList = C1118q.y(this.buttonListParam);
        }
        return this.validButtonList;
    }

    public final int p() {
        Integer num = this.buttonType;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final ImageTitle getImageTitle() {
        return this.imageTitle;
    }

    public final List<ItemList> s() {
        if (this.validItemList == null) {
            this.validItemList = C1118q.y(this.itemListParam);
        }
        return this.validItemList;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final ItemListSummary getItemListSummary() {
        return this.itemListSummary;
    }

    public String toString() {
        return "FeedContent(thumbnailCnt=" + this.thumbnailCnt + ", textItem=" + this.textItem + ", profile=" + this.profile + ", social=" + this.social + ", buttonType=" + this.buttonType + ", link=" + this.link + ", imageTitle=" + this.imageTitle + ", itemListSummary=" + this.itemListSummary + ", header=" + this.header + ", thumbnailListParam=" + this.thumbnailListParam + ", buttonListParam=" + this.buttonListParam + ", itemListParam=" + this.itemListParam + ", textAlignListParam=" + this.textAlignListParam + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Social getSocial() {
        return this.social;
    }

    public final List<TextAlignment> x() {
        if (this.validTextAlignList == null) {
            this.validTextAlignList = C1118q.y(this.textAlignListParam);
        }
        return this.validTextAlignList;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final TextItem getTextItem() {
        return this.textItem;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public /* synthetic */ FeedContent(int i, int i2, TextItem textItem, Profile profile, Social social, Integer num, Link link, ImageTitle imageTitle, ItemListSummary itemListSummary, Header header, List list, List list2, List list3, List list4, T0 t0) {
        super(i, t0);
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = textItem;
        }
        if ((i & 4) == 0) {
            this.profile = null;
        } else {
            this.profile = profile;
        }
        if ((i & 8) == 0) {
            this.social = null;
        } else {
            this.social = social;
        }
        if ((i & 16) == 0) {
            this.buttonType = null;
        } else {
            this.buttonType = num;
        }
        if ((i & 32) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
        if ((i & 64) == 0) {
            this.imageTitle = null;
        } else {
            this.imageTitle = imageTitle;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.itemListSummary = null;
        } else {
            this.itemListSummary = itemListSummary;
        }
        if ((i & 256) == 0) {
            this.header = null;
        } else {
            this.header = header;
        }
        if ((i & 512) == 0) {
            this.thumbnailListParam = null;
        } else {
            this.thumbnailListParam = list;
        }
        if ((i & 1024) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list2;
        }
        if ((i & 2048) == 0) {
            this.itemListParam = null;
        } else {
            this.itemListParam = list3;
        }
        if ((i & 4096) == 0) {
            this.textAlignListParam = null;
        } else {
            this.textAlignListParam = list4;
        }
        this.validItemList = null;
        this.validThumbnailList = null;
        this.validButtonList = null;
        this.validTextAlignList = null;
    }

    public /* synthetic */ FeedContent(int i, TextItem textItem, Profile profile, Social social, Integer num, Link link, ImageTitle imageTitle, ItemListSummary itemListSummary, Header header, List list, List list2, List list3, List list4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : textItem, (i2 & 4) != 0 ? null : profile, (i2 & 8) != 0 ? null : social, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : link, (i2 & 64) != 0 ? null : imageTitle, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : itemListSummary, (i2 & 256) != 0 ? null : header, (i2 & 512) != 0 ? null : list, (i2 & 1024) != 0 ? null : list2, (i2 & 2048) != 0 ? null : list3, (i2 & 4096) != 0 ? null : list4);
    }

    public FeedContent(int i, TextItem textItem, Profile profile, Social social, Integer num, Link link, ImageTitle imageTitle, ItemListSummary itemListSummary, Header header, List<ThumbnailListItem> list, List<ButtonListItem> list2, List<ItemList> list3, List<TextAlignment> list4) {
        this.thumbnailCnt = i;
        this.textItem = textItem;
        this.profile = profile;
        this.social = social;
        this.buttonType = num;
        this.link = link;
        this.imageTitle = imageTitle;
        this.itemListSummary = itemListSummary;
        this.header = header;
        this.thumbnailListParam = list;
        this.buttonListParam = list2;
        this.itemListParam = list3;
        this.textAlignListParam = list4;
    }
}
