package com.kakao.talk.core.loco.model.protocol;

import My0.l;
import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: GetConf.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf;", "", "Companion", "a", "Response", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$a;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GetConf {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    /* JADX INFO: compiled from: GetConf.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        public final KSerializer<GetConf> serializer() {
            return new l("com.kakao.talk.core.loco.model.protocol.GetConf", Reflection.c(GetConf.class), new KClass[]{Reflection.c(Response.class)}, new KSerializer[]{Response.a.a}, new Annotation[0]);
        }
    }

    /* JADX INFO: compiled from: GetConf.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0007BCDEF'AB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010B_\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010+\u001a\u0004\b.\u0010/R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b4\u0010+\u001a\u0004\b'\u00103R \u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u00102\u0012\u0004\b5\u0010+\u001a\u0004\b,\u00103R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u00106\u0012\u0004\b9\u0010+\u001a\u0004\b7\u00108R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010;\u0012\u0004\b=\u0010+\u001a\u0004\b:\u0010<R \u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010>\u0012\u0004\b@\u0010+\u001a\u0004\b1\u0010?¨\u0006G"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf;", "", "revision", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "ticketInfo", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "connInfoForCellular", "connInfoForWifi", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "trailerInfo", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "trailerHighInfo", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "etcInfo", "<init>", "(ILcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "d", "getRevision$annotations", "()V", "b", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "e", "()Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "getTicketInfo$annotations", "c", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "()Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "getConnInfoForCellular$annotations", "getConnInfoForWifi$annotations", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "g", "()Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "getTrailerInfo$annotations", "f", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "()Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "getTrailerHighInfo$annotations", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "()Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "getEtcInfo$annotations", "Companion", "TicketInfo", "ConnInfo", "TrailerInfo", "TrailerHighInfo", "EtcInfo", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class Response implements GetConf {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int revision;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final TicketInfo ticketInfo;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final ConnInfo connInfoForCellular;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final ConnInfo connInfoForWifi;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final TrailerInfo trailerInfo;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final TrailerHighInfo trailerHighInfo;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final EtcInfo etcInfo;

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<Response> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 32\u00020\u0001:\u0002%3B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fBs\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b(\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b)\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b*\u0010 R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b.\u0010 R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010 R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b+\u0010 ¨\u00064"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "", "", "bgKeepItv", "bgReconnItv", "bgPingItv", "fgPingItv", "connTimeout", "recvHeaderTimeout", "inSegTimeout", "outSegTimeout", "", "ports", "blockSendBufSize", "<init>", "(IIIIIIIILjava/util/List;I)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIIIIIIIILjava/util/List;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "l", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "d", "c", "g", "e", "f", "k", "h", "i", "Ljava/util/List;", "j", "()Ljava/util/List;", "Companion", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class ConnInfo {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @JvmField
            public static final KSerializer<Object>[] k = {null, null, null, null, null, null, null, null, new f<>(X.a), null};

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int bgKeepItv;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int bgReconnItv;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final int bgPingItv;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final int fgPingItv;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final int connTimeout;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final int recvHeaderTimeout;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final int inSegTimeout;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            public final int outSegTimeout;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            public final List<Integer> ports;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            public final int blockSendBufSize;

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<ConnInfo> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/loco/model/protocol/GetConf.Response.ConnInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<ConnInfo> {
                public static final a a;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    J0 j0 = new J0("com.kakao.talk.core.loco.model.protocol.GetConf.Response.ConnInfo", aVar, 10);
                    j0.p("bgKeepItv", false);
                    j0.p("bgReconnItv", false);
                    j0.p("bgPingItv", false);
                    j0.p("fgPingItv", false);
                    j0.p("connTimeout", false);
                    j0.p("recvHeaderTimeout", false);
                    j0.p("inSegTimeout", false);
                    j0.p("outSegTimeout", false);
                    j0.p("ports", false);
                    j0.p("blockSendBufSize", false);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ConnInfo deserialize(Decoder decoder) throws UnknownFieldException {
                    int iE;
                    List list;
                    int i;
                    int iE2;
                    int i2;
                    int i3;
                    int i4;
                    int i5;
                    int i6;
                    int i7;
                    int i8;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    My0.c[] cVarArr = ConnInfo.k;
                    int i9 = 9;
                    int i10 = 0;
                    if (cVarB.i()) {
                        iE = cVarB.e(serialDescriptor, 0);
                        int iE3 = cVarB.e(serialDescriptor, 1);
                        int iE4 = cVarB.e(serialDescriptor, 2);
                        int iE5 = cVarB.e(serialDescriptor, 3);
                        int iE6 = cVarB.e(serialDescriptor, 4);
                        int iE7 = cVarB.e(serialDescriptor, 5);
                        int iE8 = cVarB.e(serialDescriptor, 6);
                        int iE9 = cVarB.e(serialDescriptor, 7);
                        list = (List) cVarB.s(serialDescriptor, 8, cVarArr[8], (Object) null);
                        iE2 = cVarB.e(serialDescriptor, 9);
                        i2 = iE9;
                        i3 = iE8;
                        i4 = iE7;
                        i5 = iE5;
                        i6 = iE6;
                        i7 = iE4;
                        i = 1023;
                        i8 = iE3;
                    } else {
                        boolean z = true;
                        iE = 0;
                        int iE10 = 0;
                        int iE11 = 0;
                        int iE12 = 0;
                        int iE13 = 0;
                        int iE14 = 0;
                        int iE15 = 0;
                        int iE16 = 0;
                        List list2 = null;
                        int iE17 = 0;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            switch (iU) {
                                case -1:
                                    z = false;
                                    break;
                                case 0:
                                    i10 |= 1;
                                    iE = cVarB.e(serialDescriptor, 0);
                                    i9 = 9;
                                    break;
                                case 1:
                                    iE16 = cVarB.e(serialDescriptor, 1);
                                    i10 |= 2;
                                    i9 = 9;
                                    break;
                                case 2:
                                    iE15 = cVarB.e(serialDescriptor, 2);
                                    i10 |= 4;
                                    break;
                                case 3:
                                    iE13 = cVarB.e(serialDescriptor, 3);
                                    i10 |= 8;
                                    break;
                                case 4:
                                    iE14 = cVarB.e(serialDescriptor, 4);
                                    i10 |= 16;
                                    break;
                                case 5:
                                    iE12 = cVarB.e(serialDescriptor, 5);
                                    i10 |= 32;
                                    break;
                                case 6:
                                    iE11 = cVarB.e(serialDescriptor, 6);
                                    i10 |= 64;
                                    break;
                                case 7:
                                    iE10 = cVarB.e(serialDescriptor, 7);
                                    i10 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                                    break;
                                case 8:
                                    list2 = (List) cVarB.s(serialDescriptor, 8, cVarArr[8], list2);
                                    i10 |= 256;
                                    break;
                                case 9:
                                    iE17 = cVarB.e(serialDescriptor, i9);
                                    i10 |= 512;
                                    break;
                                default:
                                    throw new UnknownFieldException(iU);
                            }
                        }
                        list = list2;
                        i = i10;
                        iE2 = iE17;
                        i2 = iE10;
                        i3 = iE11;
                        i4 = iE12;
                        i5 = iE13;
                        i6 = iE14;
                        i7 = iE15;
                        i8 = iE16;
                    }
                    int i11 = iE;
                    cVarB.c(serialDescriptor);
                    return new ConnInfo(i, i11, i8, i7, i5, i6, i4, i3, i2, list, iE2, null);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, ConnInfo value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    ConnInfo.l(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    KSerializer<?> kSerializer = ConnInfo.k[8];
                    X x = X.a;
                    return new KSerializer[]{x, x, x, x, x, x, x, x, kSerializer, x};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            public /* synthetic */ ConnInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, List list, int i10, T0 t0) {
                if (1023 != (i & 1023)) {
                    E0.b(i, 1023, a.a.getDescriptor());
                }
                this.bgKeepItv = i2;
                this.bgReconnItv = i3;
                this.bgPingItv = i4;
                this.fgPingItv = i5;
                this.connTimeout = i6;
                this.recvHeaderTimeout = i7;
                this.inSegTimeout = i8;
                this.outSegTimeout = i9;
                this.ports = list;
                this.blockSendBufSize = i10;
            }

            @JvmStatic
            public static final /* synthetic */ void l(ConnInfo self, d output, SerialDescriptor serialDesc) {
                p[] pVarArr = k;
                output.l(serialDesc, 0, self.bgKeepItv);
                output.l(serialDesc, 1, self.bgReconnItv);
                output.l(serialDesc, 2, self.bgPingItv);
                output.l(serialDesc, 3, self.fgPingItv);
                output.l(serialDesc, 4, self.connTimeout);
                output.l(serialDesc, 5, self.recvHeaderTimeout);
                output.l(serialDesc, 6, self.inSegTimeout);
                output.l(serialDesc, 7, self.outSegTimeout);
                output.B(serialDesc, 8, pVarArr[8], self.ports);
                output.l(serialDesc, 9, self.blockSendBufSize);
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getBgKeepItv() {
                return this.bgKeepItv;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getBgPingItv() {
                return this.bgPingItv;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getBgReconnItv() {
                return this.bgReconnItv;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final int getBlockSendBufSize() {
                return this.blockSendBufSize;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ConnInfo)) {
                    return false;
                }
                ConnInfo connInfo = (ConnInfo) other;
                return this.bgKeepItv == connInfo.bgKeepItv && this.bgReconnItv == connInfo.bgReconnItv && this.bgPingItv == connInfo.bgPingItv && this.fgPingItv == connInfo.fgPingItv && this.connTimeout == connInfo.connTimeout && this.recvHeaderTimeout == connInfo.recvHeaderTimeout && this.inSegTimeout == connInfo.inSegTimeout && this.outSegTimeout == connInfo.outSegTimeout && Intrinsics.e(this.ports, connInfo.ports) && this.blockSendBufSize == connInfo.blockSendBufSize;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getConnTimeout() {
                return this.connTimeout;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final int getFgPingItv() {
                return this.fgPingItv;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final int getInSegTimeout() {
                return this.inSegTimeout;
            }

            public int hashCode() {
                return (((((((((((((((((Integer.hashCode(this.bgKeepItv) * 31) + Integer.hashCode(this.bgReconnItv)) * 31) + Integer.hashCode(this.bgPingItv)) * 31) + Integer.hashCode(this.fgPingItv)) * 31) + Integer.hashCode(this.connTimeout)) * 31) + Integer.hashCode(this.recvHeaderTimeout)) * 31) + Integer.hashCode(this.inSegTimeout)) * 31) + Integer.hashCode(this.outSegTimeout)) * 31) + this.ports.hashCode()) * 31) + Integer.hashCode(this.blockSendBufSize);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final int getOutSegTimeout() {
                return this.outSegTimeout;
            }

            public final List<Integer> j() {
                return this.ports;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final int getRecvHeaderTimeout() {
                return this.recvHeaderTimeout;
            }

            public String toString() {
                return "ConnInfo(bgKeepItv=" + this.bgKeepItv + ", bgReconnItv=" + this.bgReconnItv + ", bgPingItv=" + this.bgPingItv + ", fgPingItv=" + this.fgPingItv + ", connTimeout=" + this.connTimeout + ", recvHeaderTimeout=" + this.recvHeaderTimeout + ", inSegTimeout=" + this.inSegTimeout + ", outSegTimeout=" + this.outSegTimeout + ", ports=" + this.ports + ", blockSendBufSize=" + this.blockSendBufSize + ")";
            }

            public ConnInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, List<Integer> list, int i9) {
                Intrinsics.j(list, "ports");
                this.bgKeepItv = i;
                this.bgReconnItv = i2;
                this.bgPingItv = i3;
                this.fgPingItv = i4;
                this.connTimeout = i5;
                this.recvHeaderTimeout = i6;
                this.inSegTimeout = i7;
                this.outSegTimeout = i8;
                this.ports = list;
                this.blockSendBufSize = i9;
            }
        }

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002 *B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bBU\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b(\u0010'R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010)\u001a\u0004\b#\u0010\u0019¨\u0006+"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "", "", "writeRetryTimeout", "wakeLockTimeout", "", "", "traceRouteHost", "traceRouteHost6", "connectivityCheckUrl", "<init>", "(IILjava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIILjava/util/List;Ljava/util/List;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "e", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "Ljava/lang/String;", "Companion", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class EtcInfo {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @JvmField
            public static final KSerializer<Object>[] f;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int writeRetryTimeout;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int wakeLockTimeout;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final List<String> traceRouteHost;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final List<String> traceRouteHost6;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final String connectivityCheckUrl;

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<EtcInfo> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/loco/model/protocol/GetConf.Response.EtcInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<EtcInfo> {
                public static final a a;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    J0 j0 = new J0("com.kakao.talk.core.loco.model.protocol.GetConf.Response.EtcInfo", aVar, 5);
                    j0.p("writeRetryTimeout", false);
                    j0.p("wakeLockTimeout", false);
                    j0.p("traceRouteHost", false);
                    j0.p("traceRouteHost6", false);
                    j0.p("connectivityCheckUrl", false);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final EtcInfo deserialize(Decoder decoder) throws UnknownFieldException {
                    int iE;
                    int i;
                    int i2;
                    List list;
                    List list2;
                    String strH;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    My0.c[] cVarArr = EtcInfo.f;
                    if (cVarB.i()) {
                        iE = cVarB.e(serialDescriptor, 0);
                        int iE2 = cVarB.e(serialDescriptor, 1);
                        List list3 = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], (Object) null);
                        list2 = (List) cVarB.s(serialDescriptor, 3, cVarArr[3], (Object) null);
                        strH = cVarB.h(serialDescriptor, 4);
                        i = 31;
                        list = list3;
                        i2 = iE2;
                    } else {
                        boolean z = true;
                        iE = 0;
                        int iE3 = 0;
                        List list4 = null;
                        List list5 = null;
                        String strH2 = null;
                        int i3 = 0;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            if (iU == -1) {
                                z = false;
                            } else if (iU == 0) {
                                iE = cVarB.e(serialDescriptor, 0);
                                i3 |= 1;
                            } else if (iU == 1) {
                                iE3 = cVarB.e(serialDescriptor, 1);
                                i3 |= 2;
                            } else if (iU == 2) {
                                list4 = (List) cVarB.s(serialDescriptor, 2, cVarArr[2], list4);
                                i3 |= 4;
                            } else if (iU == 3) {
                                list5 = (List) cVarB.s(serialDescriptor, 3, cVarArr[3], list5);
                                i3 |= 8;
                            } else {
                                if (iU != 4) {
                                    throw new UnknownFieldException(iU);
                                }
                                strH2 = cVarB.h(serialDescriptor, 4);
                                i3 |= 16;
                            }
                        }
                        i = i3;
                        i2 = iE3;
                        list = list4;
                        list2 = list5;
                        strH = strH2;
                    }
                    int i4 = iE;
                    cVarB.c(serialDescriptor);
                    return new EtcInfo(i, i4, i2, list, list2, strH, null);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, EtcInfo value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    EtcInfo.g(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    KSerializer<?>[] kSerializerArr = EtcInfo.f;
                    KSerializer<?> kSerializer = kSerializerArr[2];
                    KSerializer<?> kSerializer2 = kSerializerArr[3];
                    X x = X.a;
                    return new KSerializer[]{x, x, kSerializer, kSerializer2, Y0.a};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            static {
                Y0 y0 = Y0.a;
                f = new KSerializer[]{null, null, new f<>(y0), new f<>(y0), null};
            }

            public /* synthetic */ EtcInfo(int i, int i2, int i3, List list, List list2, String str, T0 t0) {
                if (31 != (i & 31)) {
                    E0.b(i, 31, a.a.getDescriptor());
                }
                this.writeRetryTimeout = i2;
                this.wakeLockTimeout = i3;
                this.traceRouteHost = list;
                this.traceRouteHost6 = list2;
                this.connectivityCheckUrl = str;
            }

            @JvmStatic
            public static final /* synthetic */ void g(EtcInfo self, d output, SerialDescriptor serialDesc) {
                p[] pVarArr = f;
                output.l(serialDesc, 0, self.writeRetryTimeout);
                output.l(serialDesc, 1, self.wakeLockTimeout);
                output.B(serialDesc, 2, pVarArr[2], self.traceRouteHost);
                output.B(serialDesc, 3, pVarArr[3], self.traceRouteHost6);
                output.n(serialDesc, 4, self.connectivityCheckUrl);
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getConnectivityCheckUrl() {
                return this.connectivityCheckUrl;
            }

            public final List<String> c() {
                return this.traceRouteHost;
            }

            public final List<String> d() {
                return this.traceRouteHost6;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final int getWakeLockTimeout() {
                return this.wakeLockTimeout;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EtcInfo)) {
                    return false;
                }
                EtcInfo etcInfo = (EtcInfo) other;
                return this.writeRetryTimeout == etcInfo.writeRetryTimeout && this.wakeLockTimeout == etcInfo.wakeLockTimeout && Intrinsics.e(this.traceRouteHost, etcInfo.traceRouteHost) && Intrinsics.e(this.traceRouteHost6, etcInfo.traceRouteHost6) && Intrinsics.e(this.connectivityCheckUrl, etcInfo.connectivityCheckUrl);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getWriteRetryTimeout() {
                return this.writeRetryTimeout;
            }

            public int hashCode() {
                return (((((((Integer.hashCode(this.writeRetryTimeout) * 31) + Integer.hashCode(this.wakeLockTimeout)) * 31) + this.traceRouteHost.hashCode()) * 31) + this.traceRouteHost6.hashCode()) * 31) + this.connectivityCheckUrl.hashCode();
            }

            public String toString() {
                return "EtcInfo(writeRetryTimeout=" + this.writeRetryTimeout + ", wakeLockTimeout=" + this.wakeLockTimeout + ", traceRouteHost=" + this.traceRouteHost + ", traceRouteHost6=" + this.traceRouteHost6 + ", connectivityCheckUrl=" + this.connectivityCheckUrl + ")";
            }

            public EtcInfo(int i, int i2, List<String> list, List<String> list2, String str) {
                Intrinsics.j(list, "traceRouteHost");
                Intrinsics.j(list2, "traceRouteHost6");
                Intrinsics.j(str, "connectivityCheckUrl");
                this.writeRetryTimeout = i;
                this.wakeLockTimeout = i2;
                this.traceRouteHost = list;
                this.traceRouteHost6 = list2;
                this.connectivityCheckUrl = str;
            }
        }

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u001d\"B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007B;\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006#"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "", "", "", "lsl", "lsl6", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "Companion", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class TicketInfo {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            @JvmField
            public static final KSerializer<Object>[] c;

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final List<String> lsl;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final List<String> lsl6;

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<TicketInfo> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/loco/model/protocol/GetConf.Response.TicketInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<TicketInfo> {
                public static final a a;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    J0 j0 = new J0("com.kakao.talk.core.loco.model.protocol.GetConf.Response.TicketInfo", aVar, 2);
                    j0.p("lsl", false);
                    j0.p("lsl6", false);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final TicketInfo deserialize(Decoder decoder) throws UnknownFieldException {
                    List list;
                    List list2;
                    int i;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    My0.c[] cVarArr = TicketInfo.c;
                    T0 t0 = null;
                    if (cVarB.i()) {
                        list2 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], (Object) null);
                        list = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                        i = 3;
                    } else {
                        boolean z = true;
                        int i2 = 0;
                        List list3 = null;
                        List list4 = null;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            if (iU == -1) {
                                z = false;
                            } else if (iU == 0) {
                                list4 = (List) cVarB.s(serialDescriptor, 0, cVarArr[0], list4);
                                i2 |= 1;
                            } else {
                                if (iU != 1) {
                                    throw new UnknownFieldException(iU);
                                }
                                list3 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list3);
                                i2 |= 2;
                            }
                        }
                        list = list3;
                        list2 = list4;
                        i = i2;
                    }
                    cVarB.c(serialDescriptor);
                    return new TicketInfo(i, list2, list, t0);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, TicketInfo value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    TicketInfo.d(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    KSerializer<?>[] kSerializerArr = TicketInfo.c;
                    return new KSerializer[]{kSerializerArr[0], kSerializerArr[1]};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            static {
                Y0 y0 = Y0.a;
                c = new KSerializer[]{new f<>(y0), new f<>(y0)};
            }

            public /* synthetic */ TicketInfo(int i, List list, List list2, T0 t0) {
                if (3 != (i & 3)) {
                    E0.b(i, 3, a.a.getDescriptor());
                }
                this.lsl = list;
                this.lsl6 = list2;
            }

            @JvmStatic
            public static final /* synthetic */ void d(TicketInfo self, d output, SerialDescriptor serialDesc) {
                p[] pVarArr = c;
                output.B(serialDesc, 0, pVarArr[0], self.lsl);
                output.B(serialDesc, 1, pVarArr[1], self.lsl6);
            }

            public final List<String> b() {
                return this.lsl;
            }

            public final List<String> c() {
                return this.lsl6;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TicketInfo)) {
                    return false;
                }
                TicketInfo ticketInfo = (TicketInfo) other;
                return Intrinsics.e(this.lsl, ticketInfo.lsl) && Intrinsics.e(this.lsl6, ticketInfo.lsl6);
            }

            public int hashCode() {
                return (this.lsl.hashCode() * 31) + this.lsl6.hashCode();
            }

            public String toString() {
                return "TicketInfo(lsl=" + this.lsl + ", lsl6=" + this.lsl6 + ")";
            }

            public TicketInfo(List<String> list, List<String> list2) {
                Intrinsics.j(list, "lsl");
                Intrinsics.j(list2, "lsl6");
                this.lsl = list;
                this.lsl6 = list2;
            }
        }

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001c\u001fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001e\u0010\u0017¨\u0006 "}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "", "", "videoTranscodingBitrate", "videoTranscodingResolution", "<init>", "(II)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Companion", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class TrailerHighInfo {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int videoTranscodingBitrate;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int videoTranscodingResolution;

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<TrailerHighInfo> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/loco/model/protocol/GetConf.Response.TrailerHighInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<TrailerHighInfo> {
                public static final a a;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    J0 j0 = new J0("com.kakao.talk.core.loco.model.protocol.GetConf.Response.TrailerHighInfo", aVar, 2);
                    j0.p("videoTranscodingBitrate", false);
                    j0.p("videoTranscodingResolution", false);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final TrailerHighInfo deserialize(Decoder decoder) throws UnknownFieldException {
                    int iE;
                    int iE2;
                    int i;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    if (cVarB.i()) {
                        iE = cVarB.e(serialDescriptor, 0);
                        iE2 = cVarB.e(serialDescriptor, 1);
                        i = 3;
                    } else {
                        boolean z = true;
                        iE = 0;
                        int iE3 = 0;
                        int i2 = 0;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            if (iU == -1) {
                                z = false;
                            } else if (iU == 0) {
                                iE = cVarB.e(serialDescriptor, 0);
                                i2 |= 1;
                            } else {
                                if (iU != 1) {
                                    throw new UnknownFieldException(iU);
                                }
                                iE3 = cVarB.e(serialDescriptor, 1);
                                i2 |= 2;
                            }
                        }
                        iE2 = iE3;
                        i = i2;
                    }
                    cVarB.c(serialDescriptor);
                    return new TrailerHighInfo(i, iE, iE2, null);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, TrailerHighInfo value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    TrailerHighInfo.c(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    X x = X.a;
                    return new KSerializer[]{x, x};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            public /* synthetic */ TrailerHighInfo(int i, int i2, int i3, T0 t0) {
                if (3 != (i & 3)) {
                    E0.b(i, 3, a.a.getDescriptor());
                }
                this.videoTranscodingBitrate = i2;
                this.videoTranscodingResolution = i3;
            }

            @JvmStatic
            public static final /* synthetic */ void c(TrailerHighInfo self, d output, SerialDescriptor serialDesc) {
                output.l(serialDesc, 0, self.videoTranscodingBitrate);
                output.l(serialDesc, 1, self.videoTranscodingResolution);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getVideoTranscodingBitrate() {
                return this.videoTranscodingBitrate;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getVideoTranscodingResolution() {
                return this.videoTranscodingResolution;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TrailerHighInfo)) {
                    return false;
                }
                TrailerHighInfo trailerHighInfo = (TrailerHighInfo) other;
                return this.videoTranscodingBitrate == trailerHighInfo.videoTranscodingBitrate && this.videoTranscodingResolution == trailerHighInfo.videoTranscodingResolution;
            }

            public int hashCode() {
                return (Integer.hashCode(this.videoTranscodingBitrate) * 31) + Integer.hashCode(this.videoTranscodingResolution);
            }

            public String toString() {
                return "TrailerHighInfo(videoTranscodingBitrate=" + this.videoTranscodingBitrate + ", videoTranscodingResolution=" + this.videoTranscodingResolution + ")";
            }

            public TrailerHighInfo(int i, int i2) {
                this.videoTranscodingBitrate = i;
                this.videoTranscodingResolution = i2;
            }
        }

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 72\u00020\u0001:\u0002(7Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0011\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010#R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b(\u0010#R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u0010#R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010)\u001a\u0004\b+\u0010#R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b-\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b.\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b2\u0010#R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b1\u0010#R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010)\u001a\u0004\b3\u0010#R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010)\u001a\u0004\b4\u0010#R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b5\u0010#R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010)\u001a\u0004\b6\u0010#R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010)\u001a\u0004\b0\u0010#¨\u00068"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "", "", "tokenExpireTime", "resolution", "compRatio", "resolutionHD", "compRatioHD", "concurrentDownLimit", "concurrentUpLimit", "maxRelaySize", "downCheckSize", "upMaxSize", "videoUpMaxSize", "videoTranscodingBitrate", "videoTranscodingResolution", "contentExpireTime", "<init>", "(IIIIIIIIIIIIII)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IIIIIIIIIIIIIIILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "o", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "j", "b", "h", "c", "d", "i", "e", "f", "g", "k", "n", "l", "m", "Companion", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @o
        public static final /* data */ class TrailerInfo {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int tokenExpireTime;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int resolution;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final int compRatio;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final int resolutionHD;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final int compRatioHD;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final int concurrentDownLimit;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final int concurrentUpLimit;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            public final int maxRelaySize;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            public final int downCheckSize;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            public final int upMaxSize;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
            public final int videoUpMaxSize;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
            public final int videoTranscodingBitrate;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
            public final int videoTranscodingResolution;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
            public final int contentExpireTime;

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                public Companion() {
                }

                public final KSerializer<TrailerInfo> serializer() {
                    return a.a;
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }
            }

            /* JADX INFO: compiled from: GetConf.kt */
            @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/loco/model/protocol/GetConf.Response.TrailerInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Deprecated
            public /* synthetic */ class a implements N<TrailerInfo> {
                public static final a a;
                private static final SerialDescriptor descriptor;

                static {
                    a aVar = new a();
                    a = aVar;
                    J0 j0 = new J0("com.kakao.talk.core.loco.model.protocol.GetConf.Response.TrailerInfo", aVar, 14);
                    j0.p("tokenExpireTime", false);
                    j0.p("resolution", false);
                    j0.p("compRatio", false);
                    j0.p("resolutionHD", false);
                    j0.p("compRatioHD", false);
                    j0.p("concurrentDownLimit", false);
                    j0.p("concurrentUpLimit", false);
                    j0.p("maxRelaySize", false);
                    j0.p("downCheckSize", false);
                    j0.p("upMaxSize", false);
                    j0.p("videoUpMaxSize", false);
                    j0.p("videoTranscodingBitrate", false);
                    j0.p("videoTranscodingResolution", false);
                    j0.p("contentExpireTime", false);
                    descriptor = j0;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final TrailerInfo deserialize(Decoder decoder) throws UnknownFieldException {
                    int i;
                    int i2;
                    int i3;
                    int iE;
                    int i4;
                    int i5;
                    int i6;
                    int i7;
                    int i8;
                    int i9;
                    int i10;
                    int i11;
                    int i12;
                    int i13;
                    int iE2;
                    Intrinsics.j(decoder, "decoder");
                    SerialDescriptor serialDescriptor = descriptor;
                    c cVarB = decoder.b(serialDescriptor);
                    int i14 = 0;
                    if (cVarB.i()) {
                        int iE3 = cVarB.e(serialDescriptor, 0);
                        int iE4 = cVarB.e(serialDescriptor, 1);
                        int iE5 = cVarB.e(serialDescriptor, 2);
                        int iE6 = cVarB.e(serialDescriptor, 3);
                        int iE7 = cVarB.e(serialDescriptor, 4);
                        int iE8 = cVarB.e(serialDescriptor, 5);
                        int iE9 = cVarB.e(serialDescriptor, 6);
                        int iE10 = cVarB.e(serialDescriptor, 7);
                        int iE11 = cVarB.e(serialDescriptor, 8);
                        int iE12 = cVarB.e(serialDescriptor, 9);
                        int iE13 = cVarB.e(serialDescriptor, 10);
                        int iE14 = cVarB.e(serialDescriptor, 11);
                        i2 = iE3;
                        i3 = iE4;
                        iE = cVarB.e(serialDescriptor, 12);
                        i4 = iE14;
                        i5 = iE13;
                        i6 = iE12;
                        i7 = iE10;
                        i8 = iE9;
                        i9 = iE8;
                        i10 = iE6;
                        i11 = iE11;
                        i12 = iE7;
                        i13 = iE5;
                        iE2 = cVarB.e(serialDescriptor, 13);
                        i = 16383;
                    } else {
                        int i15 = 13;
                        int iE15 = 0;
                        int iE16 = 0;
                        int iE17 = 0;
                        int iE18 = 0;
                        int iE19 = 0;
                        int iE20 = 0;
                        int iE21 = 0;
                        int iE22 = 0;
                        int iE23 = 0;
                        int iE24 = 0;
                        int iE25 = 0;
                        int iE26 = 0;
                        int iE27 = 0;
                        int iE28 = 0;
                        boolean z = true;
                        while (z) {
                            int iU = cVarB.u(serialDescriptor);
                            switch (iU) {
                                case -1:
                                    z = false;
                                    i15 = 13;
                                    break;
                                case 0:
                                    iE15 = cVarB.e(serialDescriptor, 0);
                                    i14 |= 1;
                                    i15 = 13;
                                    break;
                                case 1:
                                    iE16 = cVarB.e(serialDescriptor, 1);
                                    i14 |= 2;
                                    break;
                                case 2:
                                    iE27 = cVarB.e(serialDescriptor, 2);
                                    i14 |= 4;
                                    break;
                                case 3:
                                    iE24 = cVarB.e(serialDescriptor, 3);
                                    i14 |= 8;
                                    break;
                                case 4:
                                    iE26 = cVarB.e(serialDescriptor, 4);
                                    i14 |= 16;
                                    break;
                                case 5:
                                    iE23 = cVarB.e(serialDescriptor, 5);
                                    i14 |= 32;
                                    break;
                                case 6:
                                    iE22 = cVarB.e(serialDescriptor, 6);
                                    i14 |= 64;
                                    break;
                                case 7:
                                    iE21 = cVarB.e(serialDescriptor, 7);
                                    i14 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                                    break;
                                case 8:
                                    iE25 = cVarB.e(serialDescriptor, 8);
                                    i14 |= 256;
                                    break;
                                case 9:
                                    iE20 = cVarB.e(serialDescriptor, 9);
                                    i14 |= 512;
                                    break;
                                case 10:
                                    iE19 = cVarB.e(serialDescriptor, 10);
                                    i14 |= 1024;
                                    break;
                                case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                                    iE18 = cVarB.e(serialDescriptor, 11);
                                    i14 |= 2048;
                                    break;
                                case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                                    iE17 = cVarB.e(serialDescriptor, 12);
                                    i14 |= 4096;
                                    break;
                                case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                                    iE28 = cVarB.e(serialDescriptor, i15);
                                    i14 |= 8192;
                                    break;
                                default:
                                    throw new UnknownFieldException(iU);
                            }
                        }
                        i = i14;
                        i2 = iE15;
                        i3 = iE16;
                        iE = iE17;
                        i4 = iE18;
                        i5 = iE19;
                        i6 = iE20;
                        i7 = iE21;
                        i8 = iE22;
                        i9 = iE23;
                        i10 = iE24;
                        i11 = iE25;
                        i12 = iE26;
                        i13 = iE27;
                        iE2 = iE28;
                    }
                    cVarB.c(serialDescriptor);
                    return new TrailerInfo(i, i2, i3, i13, i10, i12, i9, i8, i7, i11, i6, i5, i4, iE, iE2, null);
                }

                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final void serialize(Encoder encoder, TrailerInfo value) {
                    Intrinsics.j(encoder, "encoder");
                    Intrinsics.j(value, "value");
                    SerialDescriptor serialDescriptor = descriptor;
                    d dVarB = encoder.b(serialDescriptor);
                    TrailerInfo.o(value, dVarB, serialDescriptor);
                    dVarB.c(serialDescriptor);
                }

                public final KSerializer<?>[] childSerializers() {
                    X x = X.a;
                    return new KSerializer[]{x, x, x, x, x, x, x, x, x, x, x, x, x, x};
                }

                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }
            }

            public /* synthetic */ TrailerInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, T0 t0) {
                if (16383 != (i & 16383)) {
                    E0.b(i, 16383, a.a.getDescriptor());
                }
                this.tokenExpireTime = i2;
                this.resolution = i3;
                this.compRatio = i4;
                this.resolutionHD = i5;
                this.compRatioHD = i6;
                this.concurrentDownLimit = i7;
                this.concurrentUpLimit = i8;
                this.maxRelaySize = i9;
                this.downCheckSize = i10;
                this.upMaxSize = i11;
                this.videoUpMaxSize = i12;
                this.videoTranscodingBitrate = i13;
                this.videoTranscodingResolution = i14;
                this.contentExpireTime = i15;
            }

            @JvmStatic
            public static final /* synthetic */ void o(TrailerInfo self, d output, SerialDescriptor serialDesc) {
                output.l(serialDesc, 0, self.tokenExpireTime);
                output.l(serialDesc, 1, self.resolution);
                output.l(serialDesc, 2, self.compRatio);
                output.l(serialDesc, 3, self.resolutionHD);
                output.l(serialDesc, 4, self.compRatioHD);
                output.l(serialDesc, 5, self.concurrentDownLimit);
                output.l(serialDesc, 6, self.concurrentUpLimit);
                output.l(serialDesc, 7, self.maxRelaySize);
                output.l(serialDesc, 8, self.downCheckSize);
                output.l(serialDesc, 9, self.upMaxSize);
                output.l(serialDesc, 10, self.videoUpMaxSize);
                output.l(serialDesc, 11, self.videoTranscodingBitrate);
                output.l(serialDesc, 12, self.videoTranscodingResolution);
                output.l(serialDesc, 13, self.contentExpireTime);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getCompRatio() {
                return this.compRatio;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final int getCompRatioHD() {
                return this.compRatioHD;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getConcurrentDownLimit() {
                return this.concurrentDownLimit;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final int getConcurrentUpLimit() {
                return this.concurrentUpLimit;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final int getContentExpireTime() {
                return this.contentExpireTime;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TrailerInfo)) {
                    return false;
                }
                TrailerInfo trailerInfo = (TrailerInfo) other;
                return this.tokenExpireTime == trailerInfo.tokenExpireTime && this.resolution == trailerInfo.resolution && this.compRatio == trailerInfo.compRatio && this.resolutionHD == trailerInfo.resolutionHD && this.compRatioHD == trailerInfo.compRatioHD && this.concurrentDownLimit == trailerInfo.concurrentDownLimit && this.concurrentUpLimit == trailerInfo.concurrentUpLimit && this.maxRelaySize == trailerInfo.maxRelaySize && this.downCheckSize == trailerInfo.downCheckSize && this.upMaxSize == trailerInfo.upMaxSize && this.videoUpMaxSize == trailerInfo.videoUpMaxSize && this.videoTranscodingBitrate == trailerInfo.videoTranscodingBitrate && this.videoTranscodingResolution == trailerInfo.videoTranscodingResolution && this.contentExpireTime == trailerInfo.contentExpireTime;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final int getDownCheckSize() {
                return this.downCheckSize;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final int getMaxRelaySize() {
                return this.maxRelaySize;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final int getResolution() {
                return this.resolution;
            }

            public int hashCode() {
                return (((((((((((((((((((((((((Integer.hashCode(this.tokenExpireTime) * 31) + Integer.hashCode(this.resolution)) * 31) + Integer.hashCode(this.compRatio)) * 31) + Integer.hashCode(this.resolutionHD)) * 31) + Integer.hashCode(this.compRatioHD)) * 31) + Integer.hashCode(this.concurrentDownLimit)) * 31) + Integer.hashCode(this.concurrentUpLimit)) * 31) + Integer.hashCode(this.maxRelaySize)) * 31) + Integer.hashCode(this.downCheckSize)) * 31) + Integer.hashCode(this.upMaxSize)) * 31) + Integer.hashCode(this.videoUpMaxSize)) * 31) + Integer.hashCode(this.videoTranscodingBitrate)) * 31) + Integer.hashCode(this.videoTranscodingResolution)) * 31) + Integer.hashCode(this.contentExpireTime);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final int getResolutionHD() {
                return this.resolutionHD;
            }

            /* JADX INFO: renamed from: j, reason: from getter */
            public final int getTokenExpireTime() {
                return this.tokenExpireTime;
            }

            /* JADX INFO: renamed from: k, reason: from getter */
            public final int getUpMaxSize() {
                return this.upMaxSize;
            }

            /* JADX INFO: renamed from: l, reason: from getter */
            public final int getVideoTranscodingBitrate() {
                return this.videoTranscodingBitrate;
            }

            /* JADX INFO: renamed from: m, reason: from getter */
            public final int getVideoTranscodingResolution() {
                return this.videoTranscodingResolution;
            }

            /* JADX INFO: renamed from: n, reason: from getter */
            public final int getVideoUpMaxSize() {
                return this.videoUpMaxSize;
            }

            public String toString() {
                return "TrailerInfo(tokenExpireTime=" + this.tokenExpireTime + ", resolution=" + this.resolution + ", compRatio=" + this.compRatio + ", resolutionHD=" + this.resolutionHD + ", compRatioHD=" + this.compRatioHD + ", concurrentDownLimit=" + this.concurrentDownLimit + ", concurrentUpLimit=" + this.concurrentUpLimit + ", maxRelaySize=" + this.maxRelaySize + ", downCheckSize=" + this.downCheckSize + ", upMaxSize=" + this.upMaxSize + ", videoUpMaxSize=" + this.videoUpMaxSize + ", videoTranscodingBitrate=" + this.videoTranscodingBitrate + ", videoTranscodingResolution=" + this.videoTranscodingResolution + ", contentExpireTime=" + this.contentExpireTime + ")";
            }

            public TrailerInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                this.tokenExpireTime = i;
                this.resolution = i2;
                this.compRatio = i3;
                this.resolutionHD = i4;
                this.compRatioHD = i5;
                this.concurrentDownLimit = i6;
                this.concurrentUpLimit = i7;
                this.maxRelaySize = i8;
                this.downCheckSize = i9;
                this.upMaxSize = i10;
                this.videoUpMaxSize = i11;
                this.videoTranscodingBitrate = i12;
                this.videoTranscodingResolution = i13;
                this.contentExpireTime = i14;
            }
        }

        /* JADX INFO: compiled from: GetConf.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/loco/model/protocol/GetConf.Response.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<Response> {
            public static final a a;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                J0 j0 = new J0("com.kakao.talk.core.loco.model.protocol.GetConf.Response", aVar, 7);
                j0.p("revision", false);
                j0.p("ticket", false);
                j0.p("3g", false);
                j0.p("wifi", false);
                j0.p("trailer", false);
                j0.p("trailerh", false);
                j0.p("etc", false);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Response deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                EtcInfo etcInfo;
                int i;
                TicketInfo ticketInfo;
                ConnInfo connInfo;
                ConnInfo connInfo2;
                TrailerInfo trailerInfo;
                TrailerHighInfo trailerHighInfo;
                boolean z;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                int i2 = 6;
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    TicketInfo ticketInfo2 = (TicketInfo) cVarB.s(serialDescriptor, 1, TicketInfo.a.a, (Object) null);
                    ConnInfo.a aVar = ConnInfo.a.a;
                    ConnInfo connInfo3 = (ConnInfo) cVarB.s(serialDescriptor, 2, aVar, (Object) null);
                    ConnInfo connInfo4 = (ConnInfo) cVarB.s(serialDescriptor, 3, aVar, (Object) null);
                    TrailerInfo trailerInfo2 = (TrailerInfo) cVarB.s(serialDescriptor, 4, TrailerInfo.a.a, (Object) null);
                    TrailerHighInfo trailerHighInfo2 = (TrailerHighInfo) cVarB.s(serialDescriptor, 5, TrailerHighInfo.a.a, (Object) null);
                    etcInfo = (EtcInfo) cVarB.s(serialDescriptor, 6, EtcInfo.a.a, (Object) null);
                    trailerHighInfo = trailerHighInfo2;
                    connInfo2 = connInfo4;
                    trailerInfo = trailerInfo2;
                    connInfo = connInfo3;
                    ticketInfo = ticketInfo2;
                    i = 127;
                } else {
                    boolean z2 = true;
                    iE = 0;
                    TicketInfo ticketInfo3 = null;
                    ConnInfo connInfo5 = null;
                    ConnInfo connInfo6 = null;
                    TrailerInfo trailerInfo3 = null;
                    TrailerHighInfo trailerHighInfo3 = null;
                    int i3 = 0;
                    EtcInfo etcInfo2 = null;
                    while (z2) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z2 = false;
                                break;
                            case 0:
                                z = true;
                                iE = cVarB.e(serialDescriptor, 0);
                                i3 |= 1;
                                i2 = 6;
                                break;
                            case 1:
                                z = true;
                                ticketInfo3 = (TicketInfo) cVarB.s(serialDescriptor, 1, TicketInfo.a.a, ticketInfo3);
                                i3 |= 2;
                                i2 = 6;
                                break;
                            case 2:
                                connInfo5 = (ConnInfo) cVarB.s(serialDescriptor, 2, ConnInfo.a.a, connInfo5);
                                i3 |= 4;
                                break;
                            case 3:
                                connInfo6 = (ConnInfo) cVarB.s(serialDescriptor, 3, ConnInfo.a.a, connInfo6);
                                i3 |= 8;
                                break;
                            case 4:
                                trailerInfo3 = (TrailerInfo) cVarB.s(serialDescriptor, 4, TrailerInfo.a.a, trailerInfo3);
                                i3 |= 16;
                                break;
                            case 5:
                                trailerHighInfo3 = (TrailerHighInfo) cVarB.s(serialDescriptor, 5, TrailerHighInfo.a.a, trailerHighInfo3);
                                i3 |= 32;
                                break;
                            case 6:
                                etcInfo2 = (EtcInfo) cVarB.s(serialDescriptor, i2, EtcInfo.a.a, etcInfo2);
                                i3 |= 64;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    etcInfo = etcInfo2;
                    i = i3;
                    ticketInfo = ticketInfo3;
                    connInfo = connInfo5;
                    connInfo2 = connInfo6;
                    trailerInfo = trailerInfo3;
                    trailerHighInfo = trailerHighInfo3;
                }
                int i4 = iE;
                cVarB.c(serialDescriptor);
                return new Response(i, i4, ticketInfo, connInfo, connInfo2, trailerInfo, trailerHighInfo, etcInfo, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, Response value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                Response.h(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                ConnInfo.a aVar = ConnInfo.a.a;
                return new KSerializer[]{X.a, TicketInfo.a.a, aVar, aVar, TrailerInfo.a.a, TrailerHighInfo.a.a, EtcInfo.a.a};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ Response(int i, int i2, TicketInfo ticketInfo, ConnInfo connInfo, ConnInfo connInfo2, TrailerInfo trailerInfo, TrailerHighInfo trailerHighInfo, EtcInfo etcInfo, T0 t0) {
            if (127 != (i & 127)) {
                E0.b(i, 127, a.a.getDescriptor());
            }
            this.revision = i2;
            this.ticketInfo = ticketInfo;
            this.connInfoForCellular = connInfo;
            this.connInfoForWifi = connInfo2;
            this.trailerInfo = trailerInfo;
            this.trailerHighInfo = trailerHighInfo;
            this.etcInfo = etcInfo;
        }

        @JvmStatic
        public static final /* synthetic */ void h(Response self, d output, SerialDescriptor serialDesc) {
            output.l(serialDesc, 0, self.revision);
            output.B(serialDesc, 1, TicketInfo.a.a, self.ticketInfo);
            ConnInfo.a aVar = ConnInfo.a.a;
            output.B(serialDesc, 2, aVar, self.connInfoForCellular);
            output.B(serialDesc, 3, aVar, self.connInfoForWifi);
            output.B(serialDesc, 4, TrailerInfo.a.a, self.trailerInfo);
            output.B(serialDesc, 5, TrailerHighInfo.a.a, self.trailerHighInfo);
            output.B(serialDesc, 6, EtcInfo.a.a, self.etcInfo);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ConnInfo getConnInfoForCellular() {
            return this.connInfoForCellular;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ConnInfo getConnInfoForWifi() {
            return this.connInfoForWifi;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final EtcInfo getEtcInfo() {
            return this.etcInfo;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getRevision() {
            return this.revision;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final TicketInfo getTicketInfo() {
            return this.ticketInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            return this.revision == response.revision && Intrinsics.e(this.ticketInfo, response.ticketInfo) && Intrinsics.e(this.connInfoForCellular, response.connInfoForCellular) && Intrinsics.e(this.connInfoForWifi, response.connInfoForWifi) && Intrinsics.e(this.trailerInfo, response.trailerInfo) && Intrinsics.e(this.trailerHighInfo, response.trailerHighInfo) && Intrinsics.e(this.etcInfo, response.etcInfo);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final TrailerHighInfo getTrailerHighInfo() {
            return this.trailerHighInfo;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final TrailerInfo getTrailerInfo() {
            return this.trailerInfo;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.revision) * 31) + this.ticketInfo.hashCode()) * 31) + this.connInfoForCellular.hashCode()) * 31) + this.connInfoForWifi.hashCode()) * 31) + this.trailerInfo.hashCode()) * 31) + this.trailerHighInfo.hashCode()) * 31) + this.etcInfo.hashCode();
        }

        public String toString() {
            return "Response(revision=" + this.revision + ", ticketInfo=" + this.ticketInfo + ", connInfoForCellular=" + this.connInfoForCellular + ", connInfoForWifi=" + this.connInfoForWifi + ", trailerInfo=" + this.trailerInfo + ", trailerHighInfo=" + this.trailerHighInfo + ", etcInfo=" + this.etcInfo + ")";
        }

        public Response(int i, TicketInfo ticketInfo, ConnInfo connInfo, ConnInfo connInfo2, TrailerInfo trailerInfo, TrailerHighInfo trailerHighInfo, EtcInfo etcInfo) {
            Intrinsics.j(ticketInfo, "ticketInfo");
            Intrinsics.j(connInfo, "connInfoForCellular");
            Intrinsics.j(connInfo2, "connInfoForWifi");
            Intrinsics.j(trailerInfo, "trailerInfo");
            Intrinsics.j(trailerHighInfo, "trailerHighInfo");
            Intrinsics.j(etcInfo, "etcInfo");
            this.revision = i;
            this.ticketInfo = ticketInfo;
            this.connInfoForCellular = connInfo;
            this.connInfoForWifi = connInfo2;
            this.trailerInfo = trailerInfo;
            this.trailerHighInfo = trailerHighInfo;
            this.etcInfo = etcInfo;
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.model.protocol.GetConf$a, reason: from toString */
    /* JADX INFO: compiled from: GetConf.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/kakao/talk/core/loco/model/protocol/GetConf$a;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf;", "", "userId", "", "mccmnc", "os", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "Ljava/lang/String;", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Request implements GetConf {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long userId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String mccmnc;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String os;

        public Request(long j, String str, String str2) {
            Intrinsics.j(str, "mccmnc");
            Intrinsics.j(str2, "os");
            this.userId = j;
            this.mccmnc = str;
            this.os = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMccmnc() {
            return this.mccmnc;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getOs() {
            return this.os;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getUserId() {
            return this.userId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return this.userId == request.userId && Intrinsics.e(this.mccmnc, request.mccmnc) && Intrinsics.e(this.os, request.os);
        }

        public int hashCode() {
            return (((Long.hashCode(this.userId) * 31) + this.mccmnc.hashCode()) * 31) + this.os.hashCode();
        }

        public String toString() {
            return "Request(userId=" + this.userId + ", mccmnc=" + this.mccmnc + ", os=" + this.os + ")";
        }
    }
}
