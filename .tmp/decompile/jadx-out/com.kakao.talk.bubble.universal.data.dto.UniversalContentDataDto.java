package com.kakao.talk.bubble.universal.data.dto;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.universal.data.model.UniversalButtonData;
import com.kakao.talk.bubble.universal.data.model.UniversalChipData;
import com.kakao.talk.bubble.universal.data.model.UniversalLinkData;
import com.kakao.talk.bubble.universal.data.model.UniversalTextListData;
import com.kakao.talk.bubble.universal.data.model.UniversalTrackingData;
import com.raonsecure.common.constant.OPAuthnrVerifyType;
import com.raonsecure.oms.auth.q.oms_jb;
import io.netty.handler.ssl.SslClientHelloHandler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.C46785f;
import xn.C46786g;
import xn.C46787h;
import xn.C46793n;
import xn.C46794o;
import xn.s;
import xn.u;
import xn.v;

/* JADX INFO: compiled from: UniversalContentDataDto.kt */
/* JADX INFO: loaded from: classes8.dex */
@o
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b:\b\u0087\b\u0018\u0000 i2\u00020\u0001:\u0002:iB¹\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%B\u009d\u0002\b\u0010\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0013\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0006\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b$\u0010*J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020&HÖ\u0001¢\u0006\u0004\b5\u00106J\u001a\u00108\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b>\u0010?\u001a\u0004\b<\u0010=R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010;\u0012\u0004\bB\u0010?\u001a\u0004\bA\u0010=R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010;\u0012\u0004\bE\u0010?\u001a\u0004\bD\u0010=R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010F\u001a\u0004\bG\u00104R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bH\u0010F\u001a\u0004\bI\u00104R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u00104R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bH\u00104R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bM\u00104R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bN\u0010F\u001a\u0004\b\u0010\u00104R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010O\u0012\u0004\bQ\u0010?\u001a\u0004\bN\u0010PR\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010R\u0012\u0004\bU\u0010?\u001a\u0004\bS\u0010TR\"\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bV\u0010R\u0012\u0004\bW\u0010?\u001a\u0004\bL\u0010TR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bX\u0010F\u001a\u0004\b:\u00104R(\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u0010Y\u0012\u0004\b[\u0010?\u001a\u0004\b\u0011\u0010ZR(\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010Y\u0012\u0004\b\\\u0010?\u001a\u0004\b@\u0010ZR(\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bM\u0010Y\u0012\u0004\b]\u0010?\u001a\u0004\bC\u0010ZR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b^\u0010F\u001a\u0004\bJ\u00104R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b_\u0010F\u001a\u0004\b`\u00104R\"\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b`\u0010a\u0012\u0004\bc\u0010?\u001a\u0004\b\u001f\u0010bR\"\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010R\u0012\u0004\bd\u0010?\u001a\u0004\bV\u0010TR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bG\u0010F\u001a\u0004\b_\u00104R\u0019\u0010 \u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\b \u00104R\"\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010;\u0012\u0004\be\u0010?\u001a\u0004\bX\u0010=R\"\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bS\u0010f\u0012\u0004\bh\u0010?\u001a\u0004\b^\u0010g¨\u0006j"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "", "", "markdown", "linkify", "search", "", "txt", "txtid", "src", "darksrc", "srcid", "usrid", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "link", "", "w", "h", "alt", "", "Lcom/kakao/talk/bubble/universal/data/model/UniversalTextListData;", "items", "Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;", "buttons", "Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;", "chips", "dir", "thumb", "Lcom/kakao/talk/bubble/universal/data/model/UniversalTrackingData;", "tracking", "repeat", "t", "d", "rich", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "style", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalTrackingData;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalTrackingData;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "y", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "k", "()Ljava/lang/Boolean;", "getMarkdown$annotations", "()V", oms_jb.f259410s, "j", "getLinkify$annotations", "c", "n", "getSearch$annotations", "Ljava/lang/String;", "u", "e", "v", "f", "o", oms_jb.f259406c, "p", "i", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "()Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "getLink$annotations", "Ljava/lang/Float;", "x", "()Ljava/lang/Float;", "getW$annotations", "l", "getH$annotations", "m", "Ljava/util/List;", "()Ljava/util/List;", "getItems$annotations", "getButtons$annotations", "getChips$annotations", "q", oms_jb.f259407i, "s", "Lcom/kakao/talk/bubble/universal/data/model/UniversalTrackingData;", "()Lcom/kakao/talk/bubble/universal/data/model/UniversalTrackingData;", "getTracking$annotations", "getRepeat$annotations", "getRich$annotations", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "()Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "getStyle$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalContentDataDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f185014y = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    public final Boolean markdown;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    public final Boolean linkify;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    public final Boolean search;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    public final String txt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    public final String txtid;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    public final String src;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    public final String darksrc;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    public final String srcid;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    public final String usrid;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    public final UniversalLinkData link;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    public final Float w;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    public final Float h;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    public final String alt;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    public final List<UniversalTextListData> items;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    public final List<UniversalButtonData> buttons;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    public final List<UniversalChipData> chips;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    public final String dir;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    public final String thumb;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    public final UniversalTrackingData tracking;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    public final Float repeat;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    public final String t;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    public final String d;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    public final Boolean rich;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    public final UniversalStyleDataDto style;

    /* JADX INFO: compiled from: UniversalContentDataDto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalContentDataDto> serializer() {
            return a.f185039a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalContentDataDto() {
        this((Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (UniversalLinkData) null, (Float) null, (Float) null, (String) null, (List) null, (List) null, (List) null, (String) null, (String) null, (UniversalTrackingData) null, (Float) null, (String) null, (String) null, (Boolean) null, (UniversalStyleDataDto) null, SslClientHelloHandler.MAX_CLIENT_HELLO_LENGTH, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void y(UniversalContentDataDto self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.markdown != null) {
            output.z(serialDesc, 0, C46785f.f381182e, self.markdown);
        }
        if (output.o(serialDesc, 1) || self.linkify != null) {
            output.z(serialDesc, 1, C46785f.f381182e, self.linkify);
        }
        if (output.o(serialDesc, 2) || self.search != null) {
            output.z(serialDesc, 2, C46785f.f381182e, self.search);
        }
        if (output.o(serialDesc, 3) || self.txt != null) {
            output.z(serialDesc, 3, Y0.f87690a, self.txt);
        }
        if (output.o(serialDesc, 4) || self.txtid != null) {
            output.z(serialDesc, 4, Y0.f87690a, self.txtid);
        }
        if (output.o(serialDesc, 5) || self.src != null) {
            output.z(serialDesc, 5, Y0.f87690a, self.src);
        }
        if (output.o(serialDesc, 6) || self.darksrc != null) {
            output.z(serialDesc, 6, Y0.f87690a, self.darksrc);
        }
        if (output.o(serialDesc, 7) || self.srcid != null) {
            output.z(serialDesc, 7, Y0.f87690a, self.srcid);
        }
        if (output.o(serialDesc, 8) || self.usrid != null) {
            output.z(serialDesc, 8, Y0.f87690a, self.usrid);
        }
        if (output.o(serialDesc, 9) || self.link != null) {
            output.z(serialDesc, 9, C46794o.f381189c, self.link);
        }
        if (output.o(serialDesc, 10) || self.w != null) {
            output.z(serialDesc, 10, C46793n.f381188e, self.w);
        }
        if (output.o(serialDesc, 11) || self.h != null) {
            output.z(serialDesc, 11, C46793n.f381188e, self.h);
        }
        if (output.o(serialDesc, 12) || self.alt != null) {
            output.z(serialDesc, 12, Y0.f87690a, self.alt);
        }
        if (output.o(serialDesc, 13) || self.items != null) {
            output.z(serialDesc, 13, u.f381195d, self.items);
        }
        if (output.o(serialDesc, 14) || self.buttons != null) {
            output.z(serialDesc, 14, C46786g.f381183d, self.buttons);
        }
        if (output.o(serialDesc, 15) || self.chips != null) {
            output.z(serialDesc, 15, C46787h.f381184d, self.chips);
        }
        if (output.o(serialDesc, 16) || self.dir != null) {
            output.z(serialDesc, 16, Y0.f87690a, self.dir);
        }
        if (output.o(serialDesc, 17) || self.thumb != null) {
            output.z(serialDesc, 17, Y0.f87690a, self.thumb);
        }
        if (output.o(serialDesc, 18) || self.tracking != null) {
            output.z(serialDesc, 18, v.f381196c, self.tracking);
        }
        if (output.o(serialDesc, 19) || self.repeat != null) {
            output.z(serialDesc, 19, C46793n.f381188e, self.repeat);
        }
        if (output.o(serialDesc, 20) || self.t != null) {
            output.z(serialDesc, 20, Y0.f87690a, self.t);
        }
        if (output.o(serialDesc, 21) || self.d != null) {
            output.z(serialDesc, 21, Y0.f87690a, self.d);
        }
        if (output.o(serialDesc, 22) || self.rich != null) {
            output.z(serialDesc, 22, C46785f.f381182e, self.rich);
        }
        if (!output.o(serialDesc, 23) && self.style == null) {
            return;
        }
        output.z(serialDesc, 23, s.f381193c, self.style);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlt() {
        return this.alt;
    }

    public final List<UniversalButtonData> b() {
        return this.buttons;
    }

    public final List<UniversalChipData> c() {
        return this.chips;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDarksrc() {
        return this.darksrc;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalContentDataDto)) {
            return false;
        }
        UniversalContentDataDto universalContentDataDto = (UniversalContentDataDto) other;
        return Intrinsics.e(this.markdown, universalContentDataDto.markdown) && Intrinsics.e(this.linkify, universalContentDataDto.linkify) && Intrinsics.e(this.search, universalContentDataDto.search) && Intrinsics.e(this.txt, universalContentDataDto.txt) && Intrinsics.e(this.txtid, universalContentDataDto.txtid) && Intrinsics.e(this.src, universalContentDataDto.src) && Intrinsics.e(this.darksrc, universalContentDataDto.darksrc) && Intrinsics.e(this.srcid, universalContentDataDto.srcid) && Intrinsics.e(this.usrid, universalContentDataDto.usrid) && Intrinsics.e(this.link, universalContentDataDto.link) && Intrinsics.e(this.w, universalContentDataDto.w) && Intrinsics.e(this.h, universalContentDataDto.h) && Intrinsics.e(this.alt, universalContentDataDto.alt) && Intrinsics.e(this.items, universalContentDataDto.items) && Intrinsics.e(this.buttons, universalContentDataDto.buttons) && Intrinsics.e(this.chips, universalContentDataDto.chips) && Intrinsics.e(this.dir, universalContentDataDto.dir) && Intrinsics.e(this.thumb, universalContentDataDto.thumb) && Intrinsics.e(this.tracking, universalContentDataDto.tracking) && Intrinsics.e(this.repeat, universalContentDataDto.repeat) && Intrinsics.e(this.t, universalContentDataDto.t) && Intrinsics.e(this.d, universalContentDataDto.d) && Intrinsics.e(this.rich, universalContentDataDto.rich) && Intrinsics.e(this.style, universalContentDataDto.style);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDir() {
        return this.dir;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Float getH() {
        return this.h;
    }

    public final List<UniversalTextListData> h() {
        return this.items;
    }

    public int hashCode() {
        Boolean bool = this.markdown;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.linkify;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.search;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str = this.txt;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.txtid;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.src;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.darksrc;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.srcid;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.usrid;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UniversalLinkData universalLinkData = this.link;
        int iHashCode10 = (iHashCode9 + (universalLinkData == null ? 0 : universalLinkData.hashCode())) * 31;
        Float f7 = this.w;
        int iHashCode11 = (iHashCode10 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f11 = this.h;
        int iHashCode12 = (iHashCode11 + (f11 == null ? 0 : f11.hashCode())) * 31;
        String str7 = this.alt;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<UniversalTextListData> list = this.items;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        List<UniversalButtonData> list2 = this.buttons;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<UniversalChipData> list3 = this.chips;
        int iHashCode16 = (iHashCode15 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str8 = this.dir;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.thumb;
        int iHashCode18 = (iHashCode17 + (str9 == null ? 0 : str9.hashCode())) * 31;
        UniversalTrackingData universalTrackingData = this.tracking;
        int iHashCode19 = (iHashCode18 + (universalTrackingData == null ? 0 : universalTrackingData.hashCode())) * 31;
        Float f12 = this.repeat;
        int iHashCode20 = (iHashCode19 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str10 = this.t;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.d;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool4 = this.rich;
        int iHashCode23 = (iHashCode22 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        UniversalStyleDataDto universalStyleDataDto = this.style;
        return iHashCode23 + (universalStyleDataDto != null ? universalStyleDataDto.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final UniversalLinkData getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getLinkify() {
        return this.linkify;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getMarkdown() {
        return this.markdown;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Float getRepeat() {
        return this.repeat;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getRich() {
        return this.rich;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getSearch() {
        return this.search;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSrcid() {
        return this.srcid;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final UniversalStyleDataDto getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getThumb() {
        return this.thumb;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final UniversalTrackingData getTracking() {
        return this.tracking;
    }

    public String toString() {
        return "UniversalContentDataDto(markdown=" + this.markdown + ", linkify=" + this.linkify + ", search=" + this.search + ", txt=" + this.txt + ", txtid=" + this.txtid + ", src=" + this.src + ", darksrc=" + this.darksrc + ", srcid=" + this.srcid + ", usrid=" + this.usrid + ", link=" + this.link + ", w=" + this.w + ", h=" + this.h + ", alt=" + this.alt + ", items=" + this.items + ", buttons=" + this.buttons + ", chips=" + this.chips + ", dir=" + this.dir + ", thumb=" + this.thumb + ", tracking=" + this.tracking + ", repeat=" + this.repeat + ", t=" + this.t + ", d=" + this.d + ", rich=" + this.rich + ", style=" + this.style + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getTxt() {
        return this.txt;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getTxtid() {
        return this.txtid;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getUsrid() {
        return this.usrid;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final Float getW() {
        return this.w;
    }

    public /* synthetic */ UniversalContentDataDto(int i11, Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, String str4, String str5, String str6, UniversalLinkData universalLinkData, Float f7, Float f11, String str7, List list, List list2, List list3, String str8, String str9, UniversalTrackingData universalTrackingData, Float f12, String str10, String str11, Boolean bool4, UniversalStyleDataDto universalStyleDataDto, T0 t02) {
        if ((i11 & 1) == 0) {
            this.markdown = null;
        } else {
            this.markdown = bool;
        }
        if ((i11 & 2) == 0) {
            this.linkify = null;
        } else {
            this.linkify = bool2;
        }
        if ((i11 & 4) == 0) {
            this.search = null;
        } else {
            this.search = bool3;
        }
        if ((i11 & 8) == 0) {
            this.txt = null;
        } else {
            this.txt = str;
        }
        if ((i11 & 16) == 0) {
            this.txtid = null;
        } else {
            this.txtid = str2;
        }
        if ((i11 & 32) == 0) {
            this.src = null;
        } else {
            this.src = str3;
        }
        if ((i11 & 64) == 0) {
            this.darksrc = null;
        } else {
            this.darksrc = str4;
        }
        if ((i11 & 128) == 0) {
            this.srcid = null;
        } else {
            this.srcid = str5;
        }
        if ((i11 & 256) == 0) {
            this.usrid = null;
        } else {
            this.usrid = str6;
        }
        if ((i11 & 512) == 0) {
            this.link = null;
        } else {
            this.link = universalLinkData;
        }
        if ((i11 & 1024) == 0) {
            this.w = null;
        } else {
            this.w = f7;
        }
        if ((i11 & 2048) == 0) {
            this.h = null;
        } else {
            this.h = f11;
        }
        if ((i11 & 4096) == 0) {
            this.alt = null;
        } else {
            this.alt = str7;
        }
        if ((i11 & 8192) == 0) {
            this.items = null;
        } else {
            this.items = list;
        }
        if ((i11 & 16384) == 0) {
            this.buttons = null;
        } else {
            this.buttons = list2;
        }
        if ((32768 & i11) == 0) {
            this.chips = null;
        } else {
            this.chips = list3;
        }
        if ((65536 & i11) == 0) {
            this.dir = null;
        } else {
            this.dir = str8;
        }
        if ((131072 & i11) == 0) {
            this.thumb = null;
        } else {
            this.thumb = str9;
        }
        if ((262144 & i11) == 0) {
            this.tracking = null;
        } else {
            this.tracking = universalTrackingData;
        }
        if ((524288 & i11) == 0) {
            this.repeat = null;
        } else {
            this.repeat = f12;
        }
        if ((1048576 & i11) == 0) {
            this.t = null;
        } else {
            this.t = str10;
        }
        if ((2097152 & i11) == 0) {
            this.d = null;
        } else {
            this.d = str11;
        }
        if ((4194304 & i11) == 0) {
            this.rich = null;
        } else {
            this.rich = bool4;
        }
        if ((i11 & 8388608) == 0) {
            this.style = null;
        } else {
            this.style = universalStyleDataDto;
        }
    }

    public UniversalContentDataDto(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, String str4, String str5, String str6, UniversalLinkData universalLinkData, Float f7, Float f11, String str7, List<UniversalTextListData> list, List<UniversalButtonData> list2, List<UniversalChipData> list3, String str8, String str9, UniversalTrackingData universalTrackingData, Float f12, String str10, String str11, Boolean bool4, UniversalStyleDataDto universalStyleDataDto) {
        this.markdown = bool;
        this.linkify = bool2;
        this.search = bool3;
        this.txt = str;
        this.txtid = str2;
        this.src = str3;
        this.darksrc = str4;
        this.srcid = str5;
        this.usrid = str6;
        this.link = universalLinkData;
        this.w = f7;
        this.h = f11;
        this.alt = str7;
        this.items = list;
        this.buttons = list2;
        this.chips = list3;
        this.dir = str8;
        this.thumb = str9;
        this.tracking = universalTrackingData;
        this.repeat = f12;
        this.t = str10;
        this.d = str11;
        this.rich = bool4;
        this.style = universalStyleDataDto;
    }

    public /* synthetic */ UniversalContentDataDto(Boolean bool, Boolean bool2, Boolean bool3, String str, String str2, String str3, String str4, String str5, String str6, UniversalLinkData universalLinkData, Float f7, Float f11, String str7, List list, List list2, List list3, String str8, String str9, UniversalTrackingData universalTrackingData, Float f12, String str10, String str11, Boolean bool4, UniversalStyleDataDto universalStyleDataDto, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bool, (i11 & 2) != 0 ? null : bool2, (i11 & 4) != 0 ? null : bool3, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : str3, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? null : universalLinkData, (i11 & 1024) != 0 ? null : f7, (i11 & 2048) != 0 ? null : f11, (i11 & 4096) != 0 ? null : str7, (i11 & 8192) != 0 ? null : list, (i11 & 16384) != 0 ? null : list2, (i11 & 32768) != 0 ? null : list3, (i11 & OPAuthnrVerifyType.VERIFYTYPE_PATTERN_PRIV) != 0 ? null : str8, (i11 & OPAuthnrVerifyType.VERIFYTYPE_FINGER_PRIV) != 0 ? null : str9, (i11 & 262144) != 0 ? null : universalTrackingData, (i11 & 524288) != 0 ? null : f12, (i11 & 1048576) != 0 ? null : str10, (i11 & 2097152) != 0 ? null : str11, (i11 & 4194304) != 0 ? null : bool4, (i11 & 8388608) != 0 ? null : universalStyleDataDto);
    }
}
