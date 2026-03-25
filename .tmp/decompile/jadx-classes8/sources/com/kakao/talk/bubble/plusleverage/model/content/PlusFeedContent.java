package com.kakao.talk.bubble.plusleverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusImageTitle;
import com.kakao.talk.bubble.plusleverage.model.component.PlusItemList;
import com.kakao.talk.bubble.plusleverage.model.component.PlusItemListSummary;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusProfile;
import com.kakao.talk.bubble.plusleverage.model.component.PlusSocial;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextAlignment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusVideo;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: PlusFeedContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@n("feed")
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b_\b\u0007\u0018\u0000 \u0097\u00012\u00020\u0001:\u0004\u0098\u0001\u0097\u0001BÅ\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fBý\u0001\b\u0010\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0013\u0012\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0013\u0012\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b\u001e\u0010+J'\u00102\u001a\u0002012\u0006\u0010,\u001a\u00020\u00002\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0001¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u0011\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000204H\u0016¢\u0006\u0004\b=\u00106J\u001f\u0010@\u001a\u00020\u00022\u0006\u0010>\u001a\u0002072\b\b\u0002\u0010?\u001a\u00020\u0002¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0002¢\u0006\u0004\bB\u0010CR(\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bD\u0010E\u0012\u0004\bI\u0010J\u001a\u0004\bF\u0010C\"\u0004\bG\u0010HR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u0010K\u0012\u0004\bP\u0010J\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b5\u0010Q\u0012\u0004\bV\u0010J\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bW\u0010X\u0012\u0004\b]\u0010J\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b^\u0010_\u0012\u0004\bd\u0010J\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010e\u0012\u0004\bh\u0010J\u001a\u0004\bf\u0010gR\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010i\u0012\u0004\bl\u0010J\u001a\u0004\bj\u0010kR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bm\u0010n\u0012\u0004\bq\u0010J\u001a\u0004\bo\u0010pR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\br\u0010s\u0012\u0004\bv\u0010J\u001a\u0004\bt\u0010uR(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bw\u0010x\u0012\u0004\b{\u0010J\u001a\u0004\by\u0010zR(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010x\u0012\u0004\b}\u0010J\u001a\u0004\b|\u0010zR)\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0013\n\u0004\b~\u0010x\u0012\u0005\b\u0080\u0001\u0010J\u001a\u0004\b\u007f\u0010zR+\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010x\u0012\u0005\b\u0083\u0001\u0010J\u001a\u0005\b\u0082\u0001\u0010zR0\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bB\u0010\u0084\u0001\u0012\u0005\b\u0089\u0001\u0010J\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R4\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138F@\u0006X\u0087\u000e¢\u0006\u001c\n\u0004\bt\u0010x\u0012\u0005\b\u008d\u0001\u0010J\u001a\u0005\b\u008a\u0001\u0010z\"\u0006\b\u008b\u0001\u0010\u008c\u0001R4\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138F@\u0006X\u0087\u000e¢\u0006\u001c\n\u0004\bj\u0010x\u0012\u0005\b\u0090\u0001\u0010J\u001a\u0005\b\u008e\u0001\u0010z\"\u0006\b\u008f\u0001\u0010\u008c\u0001R5\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138F@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\u008a\u0001\u0010x\u0012\u0005\b\u0092\u0001\u0010J\u001a\u0005\b\u0081\u0001\u0010z\"\u0006\b\u0091\u0001\u0010\u008c\u0001R4\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00138F@\u0006X\u0087\u000e¢\u0006\u001c\n\u0004\bo\u0010x\u0012\u0005\b\u0095\u0001\u0010J\u001a\u0005\b\u0093\u0001\u0010z\"\u0006\b\u0094\u0001\u0010\u008c\u0001R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010xR\u001f\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010xR\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010xR\u001e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010x¨\u0006\u0099\u0001"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusCarouselChildContent;", "", "thumbnailCnt", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "profile", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "social", "buttonType", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "link", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "imageTitle", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemListSummary;", "itemListSummary", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "header", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnailListItem;", "thumbnailListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemList;", "itemListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextAlignment;", "textAlignListParam", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "video", "<init>", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;Ljava/lang/Integer;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemListSummary;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;)V", "seen0", "itemList", "thumbnailList", "buttonList", "textAlignList", "validItemList", "validThumbnailList", "validButtonList", "validTextAlignList", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;Ljava/lang/Integer;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemListSummary;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "D", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "d", "()Ljava/lang/String;", "", "h", "()F", "i", "type", "default", "m", "(Ljava/lang/String;I)I", "p", "()I", "c", "I", "A", "setThumbnailCnt", "(I)V", "getThumbnailCnt$annotations", "()V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "z", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "setTextItem", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "getTextItem$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "w", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "setProfile", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;)V", "getProfile$annotations", "f", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "x", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "setSocial", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;)V", "getSocial$annotations", "g", "Ljava/lang/Integer;", "getButtonType", "()Ljava/lang/Integer;", "setButtonType", "(Ljava/lang/Integer;)V", "getButtonType$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "u", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusLink;", "getLink$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "r", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusImageTitle;", "getImageTitle$annotations", "j", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemListSummary;", "t", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusItemListSummary;", "getItemListSummary$annotations", "k", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "q", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusHeader;", "getHeader$annotations", "l", "Ljava/util/List;", "getThumbnailListParam", "()Ljava/util/List;", "getThumbnailListParam$annotations", "getButtonListParam", "getButtonListParam$annotations", "n", "getItemListParam", "getItemListParam$annotations", "o", "getTextAlignListParam", "getTextAlignListParam$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "C", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;", "setVideo", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusVideo;)V", "getVideo$annotations", "s", "setItemList", "(Ljava/util/List;)V", "getItemList$annotations", "B", "setThumbnailList", "getThumbnailList$annotations", "setButtonList", "getButtonList$annotations", "y", "setTextAlignList", "getTextAlignList$annotations", "v", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@o
@SourceDebugExtension
public final class PlusFeedContent extends PlusCarouselChildContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int y = 8;

    @JvmField
    public static final KSerializer<Object>[] z;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int thumbnailCnt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PlusTextItem textItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PlusProfile profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PlusSocial social;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Integer buttonType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final PlusLink link;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final PlusImageTitle imageTitle;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PlusItemListSummary itemListSummary;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final PlusHeader header;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final List<PlusThumbnailListItem> thumbnailListParam;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final List<PlusItemList> itemListParam;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final List<PlusTextAlignment> textAlignListParam;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public PlusVideo video;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public List<PlusItemList> itemList;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> thumbnailList;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public List<PlusTextAlignment> textAlignList;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public List<PlusItemList> validItemList;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public List<PlusThumbnailListItem> validThumbnailList;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public List<PlusTextAlignment> validTextAlignList;

    /* JADX INFO: compiled from: PlusFeedContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusFeedContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PlusFeedContent.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<PlusFeedContent> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("feed", aVar, 18);
            j0.p("THC", true);
            j0.p("TI", true);
            j0.p("PR", true);
            j0.p("SO", true);
            j0.p("BUT", true);
            j0.p("L", true);
            j0.p("IMT", true);
            j0.p("ILS", true);
            j0.p("HD", true);
            j0.p("V", true);
            j0.p("ITL", true);
            j0.p("THL", true);
            j0.p("BUL", true);
            j0.p("TAM", true);
            j0.p("validItemList", true);
            j0.p("validThumbnailList", true);
            j0.p("validButtonList", true);
            j0.p("validTextAlignList", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PlusFeedContent deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            PlusTextItem plusTextItem;
            List list;
            PlusHeader plusHeader;
            PlusItemListSummary plusItemListSummary;
            PlusImageTitle plusImageTitle;
            Integer num;
            PlusVideo plusVideo;
            PlusLink plusLink;
            PlusSocial plusSocial;
            List list2;
            PlusProfile plusProfile;
            List list3;
            List list4;
            List list5;
            List list6;
            List list7;
            List list8;
            int i2;
            List list9;
            PlusTextItem plusTextItem2;
            List list10;
            PlusTextItem plusTextItem3;
            List list11;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = PlusFeedContent.z;
            if (cVarB.i()) {
                int iE = cVarB.e(serialDescriptor, 0);
                PlusTextItem plusTextItem4 = (PlusTextItem) cVarB.y(serialDescriptor, 1, PlusTextItem.a.a, (Object) null);
                PlusProfile plusProfile2 = (PlusProfile) cVarB.y(serialDescriptor, 2, PlusProfile.a.a, (Object) null);
                PlusSocial plusSocial2 = (PlusSocial) cVarB.y(serialDescriptor, 3, PlusSocial.a.a, (Object) null);
                Integer num2 = (Integer) cVarB.y(serialDescriptor, 4, X.a, (Object) null);
                PlusLink plusLink2 = (PlusLink) cVarB.y(serialDescriptor, 5, PlusLink.a.a, (Object) null);
                PlusImageTitle plusImageTitle2 = (PlusImageTitle) cVarB.y(serialDescriptor, 6, PlusImageTitle.a.a, (Object) null);
                PlusItemListSummary plusItemListSummary2 = (PlusItemListSummary) cVarB.y(serialDescriptor, 7, PlusItemListSummary.a.a, (Object) null);
                PlusHeader plusHeader2 = (PlusHeader) cVarB.y(serialDescriptor, 8, PlusHeader.a.a, (Object) null);
                PlusVideo plusVideo2 = (PlusVideo) cVarB.y(serialDescriptor, 9, PlusVideo.a.a, (Object) null);
                List list12 = (List) cVarB.y(serialDescriptor, 10, cVarArr[10], (Object) null);
                List list13 = (List) cVarB.y(serialDescriptor, 11, cVarArr[11], (Object) null);
                List list14 = (List) cVarB.y(serialDescriptor, 12, cVarArr[12], (Object) null);
                List list15 = (List) cVarB.y(serialDescriptor, 13, cVarArr[13], (Object) null);
                List list16 = (List) cVarB.y(serialDescriptor, 14, cVarArr[14], (Object) null);
                i = 262143;
                list3 = (List) cVarB.y(serialDescriptor, 15, cVarArr[15], (Object) null);
                list8 = (List) cVarB.y(serialDescriptor, 16, cVarArr[16], (Object) null);
                i2 = iE;
                plusVideo = plusVideo2;
                plusItemListSummary = plusItemListSummary2;
                plusImageTitle = plusImageTitle2;
                plusLink = plusLink2;
                plusSocial = plusSocial2;
                plusHeader = plusHeader2;
                num = num2;
                plusProfile = plusProfile2;
                list5 = (List) cVarB.y(serialDescriptor, 17, cVarArr[17], (Object) null);
                list = list12;
                list4 = list16;
                list6 = list15;
                plusTextItem = plusTextItem4;
                list7 = list14;
                list2 = list13;
            } else {
                int i3 = 17;
                int iE2 = 0;
                List list17 = null;
                List list18 = null;
                PlusHeader plusHeader3 = null;
                PlusItemListSummary plusItemListSummary3 = null;
                PlusImageTitle plusImageTitle3 = null;
                Integer num3 = null;
                PlusVideo plusVideo3 = null;
                PlusLink plusLink3 = null;
                PlusSocial plusSocial3 = null;
                List list19 = null;
                List list20 = null;
                List list21 = null;
                List list22 = null;
                List list23 = null;
                int i4 = 10;
                boolean z = true;
                i = 0;
                PlusTextItem plusTextItem5 = null;
                List list24 = null;
                PlusProfile plusProfile3 = null;
                while (z) {
                    int i5 = i3;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            list9 = list17;
                            plusTextItem5 = plusTextItem5;
                            z = false;
                            list17 = list9;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 0:
                            list9 = list17;
                            iE2 = cVarB.e(serialDescriptor, 0);
                            i |= 1;
                            plusTextItem5 = plusTextItem5;
                            list17 = list9;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 1:
                            i |= 2;
                            plusTextItem5 = (PlusTextItem) cVarB.y(serialDescriptor, 1, PlusTextItem.a.a, plusTextItem5);
                            list17 = list17;
                            list19 = list19;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 2:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusProfile3 = (PlusProfile) cVarB.y(serialDescriptor, 2, PlusProfile.a.a, plusProfile3);
                            i |= 4;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 3:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusSocial3 = (PlusSocial) cVarB.y(serialDescriptor, 3, PlusSocial.a.a, plusSocial3);
                            i |= 8;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 4:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            num3 = (Integer) cVarB.y(serialDescriptor, 4, X.a, num3);
                            i |= 16;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 5:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusLink3 = (PlusLink) cVarB.y(serialDescriptor, 5, PlusLink.a.a, plusLink3);
                            i |= 32;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 6:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusImageTitle3 = (PlusImageTitle) cVarB.y(serialDescriptor, 6, PlusImageTitle.a.a, plusImageTitle3);
                            i |= 64;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 7:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusItemListSummary3 = (PlusItemListSummary) cVarB.y(serialDescriptor, 7, PlusItemListSummary.a.a, plusItemListSummary3);
                            i |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 8:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusHeader3 = (PlusHeader) cVarB.y(serialDescriptor, 8, PlusHeader.a.a, plusHeader3);
                            i |= 256;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 9:
                            plusTextItem2 = plusTextItem5;
                            list10 = list17;
                            plusVideo3 = (PlusVideo) cVarB.y(serialDescriptor, 9, PlusVideo.a.a, plusVideo3);
                            i |= 512;
                            list17 = list10;
                            plusTextItem5 = plusTextItem2;
                            i3 = 17;
                            i4 = 10;
                            break;
                        case 10:
                            plusTextItem3 = plusTextItem5;
                            list11 = list17;
                            list18 = (List) cVarB.y(serialDescriptor, i4, cVarArr[i4], list18);
                            i |= 1024;
                            list17 = list11;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            plusTextItem3 = plusTextItem5;
                            list11 = list17;
                            list24 = (List) cVarB.y(serialDescriptor, 11, cVarArr[11], list24);
                            i |= 2048;
                            list17 = list11;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            plusTextItem3 = plusTextItem5;
                            list19 = (List) cVarB.y(serialDescriptor, 12, cVarArr[12], list19);
                            i |= 4096;
                            list17 = list17;
                            list20 = list20;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            plusTextItem3 = plusTextItem5;
                            list11 = list17;
                            list20 = (List) cVarB.y(serialDescriptor, 13, cVarArr[13], list20);
                            i |= 8192;
                            list21 = list21;
                            list17 = list11;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            plusTextItem3 = plusTextItem5;
                            list11 = list17;
                            list21 = (List) cVarB.y(serialDescriptor, 14, cVarArr[14], list21);
                            i |= Op.c.DELETED_ALL_CHAT_TYPE;
                            list22 = list22;
                            list17 = list11;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case 15:
                            plusTextItem3 = plusTextItem5;
                            list11 = list17;
                            list23 = list23;
                            list22 = (List) cVarB.y(serialDescriptor, 15, cVarArr[15], list22);
                            i |= Op.c.OPENLINK_ILLEGAL_BLIND;
                            list17 = list11;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case 16:
                            plusTextItem3 = plusTextItem5;
                            list11 = list17;
                            list23 = (List) cVarB.y(serialDescriptor, 16, cVarArr[16], list23);
                            i |= 65536;
                            list17 = list11;
                            plusTextItem5 = plusTextItem3;
                            i3 = 17;
                            break;
                        case 17:
                            list17 = (List) cVarB.y(serialDescriptor, i5, cVarArr[i5], list17);
                            i |= 131072;
                            i3 = i5;
                            plusTextItem5 = plusTextItem5;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                plusTextItem = plusTextItem5;
                list = list18;
                plusHeader = plusHeader3;
                plusItemListSummary = plusItemListSummary3;
                plusImageTitle = plusImageTitle3;
                num = num3;
                plusVideo = plusVideo3;
                plusLink = plusLink3;
                plusSocial = plusSocial3;
                list2 = list24;
                plusProfile = plusProfile3;
                list3 = list22;
                list4 = list21;
                list5 = list17;
                list6 = list20;
                list7 = list19;
                list8 = list23;
                i2 = iE2;
            }
            int i6 = i;
            cVarB.c(serialDescriptor);
            return new PlusFeedContent(i6, i2, plusTextItem, plusProfile, plusSocial, num, plusLink, plusImageTitle, plusItemListSummary, plusHeader, plusVideo, list, list2, list7, list6, list4, list3, list8, list5, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, PlusFeedContent value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            PlusFeedContent.D(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = PlusFeedContent.z;
            KSerializer<?> kSerializer = X.a;
            return new KSerializer[]{kSerializer, Ny0.a.u(PlusTextItem.a.a), Ny0.a.u(PlusProfile.a.a), Ny0.a.u(PlusSocial.a.a), Ny0.a.u(kSerializer), Ny0.a.u(PlusLink.a.a), Ny0.a.u(PlusImageTitle.a.a), Ny0.a.u(PlusItemListSummary.a.a), Ny0.a.u(PlusHeader.a.a), Ny0.a.u(PlusVideo.a.a), Ny0.a.u(kSerializerArr[10]), Ny0.a.u(kSerializerArr[11]), Ny0.a.u(kSerializerArr[12]), Ny0.a.u(kSerializerArr[13]), Ny0.a.u(kSerializerArr[14]), Ny0.a.u(kSerializerArr[15]), Ny0.a.u(kSerializerArr[16]), Ny0.a.u(kSerializerArr[17])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        PlusItemList.a aVar = PlusItemList.a.a;
        KSerializer<Object> fVar = new f<>(aVar);
        PlusThumbnailListItem.a aVar2 = PlusThumbnailListItem.a.a;
        KSerializer<Object> fVar2 = new f<>(aVar2);
        PlusButtonListItem.a aVar3 = PlusButtonListItem.a.a;
        KSerializer<Object> fVar3 = new f<>(aVar3);
        PlusTextAlignment.a aVar4 = PlusTextAlignment.a.a;
        z = new KSerializer[]{null, null, null, null, null, null, null, null, null, null, fVar, fVar2, fVar3, new f<>(aVar4), new f<>(aVar), new f<>(aVar2), new f<>(aVar3), new f<>(aVar4)};
    }

    public PlusFeedContent() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    @JvmStatic
    public static final /* synthetic */ void D(PlusFeedContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = z;
        if (output.o(serialDesc, 0) || self.thumbnailCnt != 0) {
            output.l(serialDesc, 0, self.thumbnailCnt);
        }
        if (output.o(serialDesc, 1) || self.textItem != null) {
            output.z(serialDesc, 1, PlusTextItem.a.a, self.textItem);
        }
        if (output.o(serialDesc, 2) || self.profile != null) {
            output.z(serialDesc, 2, PlusProfile.a.a, self.profile);
        }
        if (output.o(serialDesc, 3) || self.social != null) {
            output.z(serialDesc, 3, PlusSocial.a.a, self.social);
        }
        if (output.o(serialDesc, 4) || self.buttonType != null) {
            output.z(serialDesc, 4, X.a, self.buttonType);
        }
        if (output.o(serialDesc, 5) || self.link != null) {
            output.z(serialDesc, 5, PlusLink.a.a, self.link);
        }
        if (output.o(serialDesc, 6) || self.imageTitle != null) {
            output.z(serialDesc, 6, PlusImageTitle.a.a, self.imageTitle);
        }
        if (output.o(serialDesc, 7) || self.itemListSummary != null) {
            output.z(serialDesc, 7, PlusItemListSummary.a.a, self.itemListSummary);
        }
        if (output.o(serialDesc, 8) || self.header != null) {
            output.z(serialDesc, 8, PlusHeader.a.a, self.header);
        }
        if (output.o(serialDesc, 9) || self.video != null) {
            output.z(serialDesc, 9, PlusVideo.a.a, self.video);
        }
        if (output.o(serialDesc, 10) || !Intrinsics.e(self.s(), self.itemListParam)) {
            output.z(serialDesc, 10, pVarArr[10], self.s());
        }
        if (output.o(serialDesc, 11) || !Intrinsics.e(self.B(), self.thumbnailListParam)) {
            output.z(serialDesc, 11, pVarArr[11], self.B());
        }
        if (output.o(serialDesc, 12) || !Intrinsics.e(self.o(), self.buttonListParam)) {
            output.z(serialDesc, 12, pVarArr[12], self.o());
        }
        if (output.o(serialDesc, 13) || !Intrinsics.e(self.y(), self.textAlignListParam)) {
            output.z(serialDesc, 13, pVarArr[13], self.y());
        }
        if (output.o(serialDesc, 14) || self.validItemList != null) {
            output.z(serialDesc, 14, pVarArr[14], self.validItemList);
        }
        if (output.o(serialDesc, 15) || self.validThumbnailList != null) {
            output.z(serialDesc, 15, pVarArr[15], self.validThumbnailList);
        }
        if (output.o(serialDesc, 16) || self.validButtonList != null) {
            output.z(serialDesc, 16, pVarArr[16], self.validButtonList);
        }
        if (!output.o(serialDesc, 17) && self.validTextAlignList == null) {
            return;
        }
        output.z(serialDesc, 17, pVarArr[17], self.validTextAlignList);
    }

    public static /* synthetic */ int n(PlusFeedContent plusFeedContent, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8388611;
        }
        return plusFeedContent.m(str, i);
    }

    public static final String v(String str, String str2) {
        if ((str == null || StringsKt__StringsKt.z0(str)) && (str2 == null || StringsKt__StringsKt.z0(str2))) {
            return null;
        }
        if (str == null || StringsKt__StringsKt.z0(str)) {
            str = "";
        }
        if (str2 == null || StringsKt__StringsKt.z0(str2)) {
            return str;
        }
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            str = str + "\n\n";
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final int getThumbnailCnt() {
        return this.thumbnailCnt;
    }

    public final List<PlusThumbnailListItem> B() {
        if (this.validThumbnailList == null) {
            this.validThumbnailList = C2534m.p(this.thumbnailList);
        }
        return this.validThumbnailList;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final PlusVideo getVideo() {
        return this.video;
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public String d() {
        String strV;
        PlusHeader plusHeader = this.header;
        String strV2 = plusHeader != null ? v(plusHeader.d(), plusHeader.a()) : null;
        PlusTextItem plusTextItem = this.textItem;
        if (plusTextItem == null || (strV = v(plusTextItem.d(), plusTextItem.a())) == null) {
            if (strV2 == null || strV2.length() <= 0) {
                return null;
            }
            return strV2;
        }
        if (strV2 == null) {
            return strV;
        }
        return strV2 + "\n\n" + strV;
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        PlusTextItem plusTextItem = this.textItem;
        boolean z2 = plusTextItem != null && plusTextItem.isValid();
        o();
        List<PlusThumbnailListItem> listB = B();
        boolean z3 = listB != null && (listB.isEmpty() ^ true);
        PlusImageTitle plusImageTitle = this.imageTitle;
        boolean z4 = plusImageTitle != null && plusImageTitle.isValid();
        List<PlusItemList> listS = s();
        boolean z5 = listS != null && (listS.isEmpty() ^ true);
        PlusHeader plusHeader = this.header;
        boolean z6 = plusHeader != null && plusHeader.isValid();
        PlusProfile plusProfile = this.profile;
        boolean z7 = plusProfile != null && plusProfile.isValid();
        PlusSocial plusSocial = this.social;
        boolean z8 = plusSocial != null && plusSocial.isValid();
        PlusVideo plusVideo = this.video;
        return z2 || z3 || z4 || z5 || z6 || z7 || z8 || (plusVideo != null && plusVideo.isValid());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    @Override // com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float h() {
        /*
            r3 = this;
            java.util.List r0 = r3.B()
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L19
        Le:
            com.kakao.talk.bubble.plusleverage.model.component.PlusVideo r0 = r3.video
            if (r0 == 0) goto L76
            boolean r0 = r0.isValid()
            r1 = 1
            if (r0 != r1) goto L76
        L19:
            com.kakao.talk.bubble.plusleverage.model.component.PlusVideo r0 = r3.video
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L3e
            boolean r2 = r0.isValid()
            if (r2 == 0) goto L3e
            boolean r2 = r0.h()
            if (r2 == 0) goto L2c
            return r1
        L2c:
            int r2 = r0.getHeight()
            if (r2 == 0) goto L3e
            int r3 = r0.getWidth()
            float r3 = (float) r3
            int r0 = r0.getHeight()
        L3b:
            float r0 = (float) r0
            float r3 = r3 / r0
            return r3
        L3e:
            java.util.List r0 = r3.B()
            if (r0 == 0) goto L71
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L71
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem r0 = (com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem) r0
            com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail r0 = r0.getThumbnail()
            if (r0 == 0) goto L71
            boolean r2 = r0.f()
            if (r2 == 0) goto L61
            return r1
        L61:
            int r1 = r0.getHeight()
            if (r1 == 0) goto L71
            int r3 = r0.getWidth()
            float r3 = (float) r3
            int r0 = r0.getHeight()
            goto L3b
        L71:
            float r3 = super.h()
            return r3
        L76:
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent.h():float");
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselChildContent
    public boolean i() {
        List<PlusThumbnailListItem> listB = B();
        if (listB == null) {
            return false;
        }
        List<PlusThumbnailListItem> list = listB;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PlusThumbnailListItem) it.next()).getThumbnail());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PlusThumbnail plusThumbnail = (PlusThumbnail) obj;
            if (plusThumbnail != null && plusThumbnail.f()) {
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
        List<PlusTextAlignment> listY = y();
        if (listY != null) {
            Iterator<T> it = listY.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                PlusTextAlignment plusTextAlignment = (PlusTextAlignment) next;
                if (plusTextAlignment.isValid() && Intrinsics.e(plusTextAlignment.getType(), type)) {
                    break;
                }
            }
            PlusTextAlignment plusTextAlignment2 = (PlusTextAlignment) next;
            if (plusTextAlignment2 != null && (align = plusTextAlignment2.getAlign()) != null) {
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

    public final List<PlusButtonListItem> o() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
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
    public final PlusHeader getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final PlusImageTitle getImageTitle() {
        return this.imageTitle;
    }

    public final List<PlusItemList> s() {
        if (this.validItemList == null) {
            this.validItemList = C2534m.p(this.itemList);
        }
        return this.validItemList;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final PlusItemListSummary getItemListSummary() {
        return this.itemListSummary;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final PlusLink getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final PlusProfile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final PlusSocial getSocial() {
        return this.social;
    }

    public final List<PlusTextAlignment> y() {
        if (this.validTextAlignList == null) {
            this.validTextAlignList = C2534m.p(this.textAlignList);
        }
        return this.validTextAlignList;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final PlusTextItem getTextItem() {
        return this.textItem;
    }

    public /* synthetic */ PlusFeedContent(int i, int i2, PlusTextItem plusTextItem, PlusProfile plusProfile, PlusSocial plusSocial, Integer num, PlusLink plusLink, PlusImageTitle plusImageTitle, PlusItemListSummary plusItemListSummary, PlusHeader plusHeader, PlusVideo plusVideo, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, T0 t0) {
        super(i, t0);
        this.thumbnailCnt = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.textItem = null;
        } else {
            this.textItem = plusTextItem;
        }
        if ((i & 4) == 0) {
            this.profile = null;
        } else {
            this.profile = plusProfile;
        }
        if ((i & 8) == 0) {
            this.social = null;
        } else {
            this.social = plusSocial;
        }
        if ((i & 16) == 0) {
            this.buttonType = null;
        } else {
            this.buttonType = num;
        }
        if ((i & 32) == 0) {
            this.link = null;
        } else {
            this.link = plusLink;
        }
        if ((i & 64) == 0) {
            this.imageTitle = null;
        } else {
            this.imageTitle = plusImageTitle;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.itemListSummary = null;
        } else {
            this.itemListSummary = plusItemListSummary;
        }
        if ((i & 256) == 0) {
            this.header = null;
        } else {
            this.header = plusHeader;
        }
        this.thumbnailListParam = null;
        this.buttonListParam = null;
        this.itemListParam = null;
        this.textAlignListParam = null;
        if ((i & 512) == 0) {
            this.video = null;
        } else {
            this.video = plusVideo;
        }
        if ((i & 1024) == 0) {
            this.itemList = null;
        } else {
            this.itemList = list;
        }
        if ((i & 2048) == 0) {
            this.thumbnailList = null;
        } else {
            this.thumbnailList = list2;
        }
        if ((i & 4096) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list3;
        }
        if ((i & 8192) == 0) {
            this.textAlignList = null;
        } else {
            this.textAlignList = list4;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.validItemList = null;
        } else {
            this.validItemList = list5;
        }
        if ((32768 & i) == 0) {
            this.validThumbnailList = null;
        } else {
            this.validThumbnailList = list6;
        }
        if ((65536 & i) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list7;
        }
        if ((i & 131072) == 0) {
            this.validTextAlignList = null;
        } else {
            this.validTextAlignList = list8;
        }
    }

    public /* synthetic */ PlusFeedContent(int i, PlusTextItem plusTextItem, PlusProfile plusProfile, PlusSocial plusSocial, Integer num, PlusLink plusLink, PlusImageTitle plusImageTitle, PlusItemListSummary plusItemListSummary, PlusHeader plusHeader, List list, List list2, List list3, List list4, PlusVideo plusVideo, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : plusTextItem, (i2 & 4) != 0 ? null : plusProfile, (i2 & 8) != 0 ? null : plusSocial, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : plusLink, (i2 & 64) != 0 ? null : plusImageTitle, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : plusItemListSummary, (i2 & 256) != 0 ? null : plusHeader, (i2 & 512) != 0 ? null : list, (i2 & 1024) != 0 ? null : list2, (i2 & 2048) != 0 ? null : list3, (i2 & 4096) != 0 ? null : list4, (i2 & 8192) != 0 ? null : plusVideo);
    }

    public PlusFeedContent(int i, PlusTextItem plusTextItem, PlusProfile plusProfile, PlusSocial plusSocial, Integer num, PlusLink plusLink, PlusImageTitle plusImageTitle, PlusItemListSummary plusItemListSummary, PlusHeader plusHeader, List<PlusThumbnailListItem> list, List<PlusButtonListItem> list2, List<PlusItemList> list3, List<PlusTextAlignment> list4, PlusVideo plusVideo) {
        this.thumbnailCnt = i;
        this.textItem = plusTextItem;
        this.profile = plusProfile;
        this.social = plusSocial;
        this.buttonType = num;
        this.link = plusLink;
        this.imageTitle = plusImageTitle;
        this.itemListSummary = plusItemListSummary;
        this.header = plusHeader;
        this.thumbnailListParam = list;
        this.buttonListParam = list2;
        this.itemListParam = list3;
        this.textAlignListParam = list4;
        this.video = plusVideo;
        this.itemList = list3;
        this.thumbnailList = list;
        this.buttonList = list2;
        this.textAlignList = list4;
    }
}
