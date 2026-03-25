package com.kakao.talk.drawer.warehouse.repository.api.data;

import L00.z0;
import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.i0;
import Ry0.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.drawer.warehouse.repository.api.data.ChatLog;
import com.kakao.talk.util.DataBaseResourceCrypto;
import cs.C1916c;
import iq.EnumC2825b;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000 x2\u00020\u0001:\u0003yzxB»\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018B±\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\"2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0005¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0005¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b1\u0010.J\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u000102HÖ\u0003¢\u0006\u0004\b5\u00106R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010:R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u00108\u0012\u0004\b?\u0010<\u001a\u0004\b>\u0010:R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b@\u0010A\u0012\u0004\bC\u0010<\u001a\u0004\bB\u0010.R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u00108\u0012\u0004\bF\u0010<\u001a\u0004\bE\u0010:R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u0010<\u001a\u0004\bI\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010L\u0012\u0004\bO\u0010<\u001a\u0004\bM\u0010NR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010P\u0012\u0004\bS\u0010<\u001a\u0004\bQ\u0010RR*\u0010\f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u0010H\u0012\u0004\bW\u0010<\u001a\u0004\bT\u00100\"\u0004\bU\u0010VR \u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bX\u00108\u0012\u0004\bZ\u0010<\u001a\u0004\bY\u0010:R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b[\u0010P\u0012\u0004\b]\u0010<\u001a\u0004\b\\\u0010RR\"\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b^\u0010H\u0012\u0004\b`\u0010<\u001a\u0004\b_\u00100R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\ba\u0010L\u0012\u0004\bc\u0010<\u001a\u0004\bb\u0010NR \u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bd\u00108\u0012\u0004\bf\u0010<\u001a\u0004\be\u0010:R*\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bg\u0010H\u0012\u0004\bj\u0010<\u001a\u0004\bh\u00100\"\u0004\bi\u0010VR(\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bk\u0010H\u0012\u0004\bn\u0010<\u001a\u0004\bl\u00100\"\u0004\bm\u0010VR \u0010\u0014\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bo\u0010H\u0012\u0004\bq\u0010<\u001a\u0004\bp\u00100R \u0010\u0015\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\br\u0010H\u0012\u0004\bt\u0010<\u001a\u0004\bs\u00100R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bu\u0010P\u0012\u0004\bw\u0010<\u001a\u0004\bv\u0010R¨\u0006}²\u0006\f\u0010|\u001a\u00020{8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog;", "Landroid/os/Parcelable;", "", "chatId", "id", "", "type", "authorId", "", "message", "threadId", "scope", "attachment", "sendAt", "referer", "supplement", "prevId", "msgId", "encMessage", "encAuthorId", "securedKey", "iv", "revision", "<init>", "(JJIJLjava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJILjava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "x", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lcs/c;", "u", "()Lcs/c;", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "C", "J", "getChatId", "()J", "getChatId$annotations", "()V", "D", "h", "getId$annotations", "E", "I", "getType", "getType$annotations", "F", "getAuthorId", "getAuthorId$annotations", "G", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "H", "Ljava/lang/Long;", "getThreadId", "()Ljava/lang/Long;", "getThreadId$annotations", "Ljava/lang/Integer;", "getScope", "()Ljava/lang/Integer;", "getScope$annotations", "getAttachment", "l", "(Ljava/lang/String;)V", "getAttachment$annotations", "K", "k", "getSendAt$annotations", "L", "getReferer", "getReferer$annotations", "M", "getSupplement", "getSupplement$annotations", "N", "getPrevId", "getPrevId$annotations", "O", "getMsgId", "getMsgId$annotations", "P", "c", "q", "getEncMessage$annotations", "Q", "b", "m", "getEncAuthorId$annotations", "R", "j", "getSecuredKey$annotations", "S", "i", "getIv$annotations", "T", "getRevision", "getRevision$annotations", "Companion", "ChatLogVField", "a", "Lorg/json/JSONObject;", "supplementJSONObject", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class ChatLog implements Parcelable {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final Long threadId;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final Integer scope;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public String attachment;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final long sendAt;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final Integer referer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final String supplement;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final Long prevId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final long msgId;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public String encMessage;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public String encAuthorId;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final String securedKey;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final String iv;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
    public final Integer revision;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int U = 8;
    public static final Parcelable.Creator<ChatLog> CREATOR = new b();

    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002\u0014-B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBA\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010!\u001a\u0004\b$\u0010\u0017R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010#\u0012\u0004\b'\u0010!\u001a\u0004\b&\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010!\u001a\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField;", "", "", "enc", "", "origin", "c", "modifyRevision", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getEnc", "getEnc$annotations", "()V", "b", "Ljava/lang/String;", "getOrigin", "getOrigin$annotations", "getC", "getC$annotations", "d", "Ljava/lang/Integer;", "getModifyRevision", "()Ljava/lang/Integer;", "getModifyRevision$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final /* data */ class ChatLogVField {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int enc;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String origin;
        public final String c;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final Integer modifyRevision;

        /* JADX INFO: compiled from: ChatLog.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<ChatLogVField> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: ChatLog.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/data/ChatLog.ChatLogVField.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$ChatLogVField;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<ChatLogVField> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.data.ChatLog.ChatLogVField", aVar, 4);
                j0.p("enc", false);
                j0.p("origin", false);
                j0.p("c", false);
                j0.p("modifyRevision", false);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ChatLogVField deserialize(Decoder decoder) throws UnknownFieldException {
                int iE;
                int i;
                String str;
                String str2;
                Integer num;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                if (cVarB.i()) {
                    iE = cVarB.e(serialDescriptor, 0);
                    Y0 y0 = Y0.a;
                    String str3 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String str4 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    num = (Integer) cVarB.y(serialDescriptor, 3, X.a, (Object) null);
                    str2 = str4;
                    str = str3;
                    i = 15;
                } else {
                    boolean z = true;
                    iE = 0;
                    String str5 = null;
                    String str6 = null;
                    Integer num2 = null;
                    int i2 = 0;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            iE = cVarB.e(serialDescriptor, 0);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str5 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str5);
                            i2 |= 2;
                        } else if (iU == 2) {
                            str6 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str6);
                            i2 |= 4;
                        } else {
                            if (iU != 3) {
                                throw new UnknownFieldException(iU);
                            }
                            num2 = (Integer) cVarB.y(serialDescriptor, 3, X.a, num2);
                            i2 |= 8;
                        }
                    }
                    i = i2;
                    str = str5;
                    str2 = str6;
                    num = num2;
                }
                int i3 = iE;
                cVarB.c(serialDescriptor);
                return new ChatLogVField(i, i3, str, str2, num, null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, ChatLogVField value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                ChatLogVField.a(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializer = X.a;
                Y0 y0 = Y0.a;
                return new KSerializer[]{kSerializer, Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(kSerializer)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public /* synthetic */ ChatLogVField(int i, int i2, String str, String str2, Integer num, T0 t0) {
            if (15 != (i & 15)) {
                E0.b(i, 15, a.a.getDescriptor());
            }
            this.enc = i2;
            this.origin = str;
            this.c = str2;
            this.modifyRevision = num;
        }

        @JvmStatic
        public static final /* synthetic */ void a(ChatLogVField self, d output, SerialDescriptor serialDesc) {
            output.l(serialDesc, 0, self.enc);
            Y0 y0 = Y0.a;
            output.z(serialDesc, 1, y0, self.origin);
            output.z(serialDesc, 2, y0, self.c);
            output.z(serialDesc, 3, X.a, self.modifyRevision);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatLogVField)) {
                return false;
            }
            ChatLogVField chatLogVField = (ChatLogVField) other;
            return this.enc == chatLogVField.enc && Intrinsics.e(this.origin, chatLogVField.origin) && Intrinsics.e(this.c, chatLogVField.c) && Intrinsics.e(this.modifyRevision, chatLogVField.modifyRevision);
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.enc) * 31;
            String str = this.origin;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Integer num = this.modifyRevision;
            return iHashCode3 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "ChatLogVField(enc=" + this.enc + ", origin=" + this.origin + ", c=" + this.c + ", modifyRevision=" + this.modifyRevision + ")";
        }

        public ChatLogVField(int i, String str, String str2, Integer num) {
            this.enc = i;
            this.origin = str;
            this.c = str2;
            this.modifyRevision = num;
        }
    }

    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatLog> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/data/ChatLog.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/ChatLog;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatLog> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.data.ChatLog", aVar, 16);
            j0.p("chatId", false);
            j0.p("logId", false);
            j0.p("type", false);
            j0.p("threadId", true);
            j0.p("scope", true);
            j0.p("attachment", true);
            j0.p("sendAt", false);
            j0.p("referer", true);
            j0.p("supplement", true);
            j0.p("prevId", true);
            j0.p("msgId", false);
            j0.p("encMessage", true);
            j0.p("encAuthorId", false);
            j0.p("securedKey", false);
            j0.p("iv", false);
            j0.p("revision", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatLog deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            int i2;
            String str;
            Integer num;
            Long l;
            long j;
            Integer num2;
            String str2;
            Long l2;
            Integer num3;
            String str3;
            String str4;
            String str5;
            String strH;
            long j2;
            long j3;
            long j4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            char c = '\t';
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                int iE = cVarB.e(serialDescriptor, 2);
                i0 i0Var = i0.a;
                Long l3 = (Long) cVarB.y(serialDescriptor, 3, i0Var, (Object) null);
                X x = X.a;
                Integer num4 = (Integer) cVarB.y(serialDescriptor, 4, x, (Object) null);
                Y0 y0 = Y0.a;
                String str6 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                long jD3 = cVarB.d(serialDescriptor, 6);
                Integer num5 = (Integer) cVarB.y(serialDescriptor, 7, x, (Object) null);
                String str7 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                Long l4 = (Long) cVarB.y(serialDescriptor, 9, i0Var, (Object) null);
                long jD4 = cVarB.d(serialDescriptor, 10);
                String str8 = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                String strH2 = cVarB.h(serialDescriptor, 12);
                String strH3 = cVarB.h(serialDescriptor, 13);
                i = 65535;
                strH = cVarB.h(serialDescriptor, 14);
                num2 = (Integer) cVarB.y(serialDescriptor, 15, x, (Object) null);
                l2 = l4;
                j = jD2;
                str2 = str8;
                str4 = strH2;
                num3 = num5;
                str3 = str7;
                str = str6;
                l = l3;
                str5 = strH3;
                num = num4;
                i2 = iE;
                j2 = jD;
                j3 = jD3;
                j4 = jD4;
            } else {
                long jD5 = 0;
                boolean z = true;
                int iE2 = 0;
                String str9 = null;
                Integer num6 = null;
                Integer num7 = null;
                String str10 = null;
                Long l5 = null;
                Integer num8 = null;
                String str11 = null;
                String strH4 = null;
                String strH5 = null;
                String strH6 = null;
                long jD6 = 0;
                long jD7 = 0;
                long jD8 = 0;
                i = 0;
                Long l6 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            c = '\t';
                            break;
                        case 0:
                            jD6 = cVarB.d(serialDescriptor, 0);
                            i |= 1;
                            c = '\t';
                            break;
                        case 1:
                            i |= 2;
                            jD5 = cVarB.d(serialDescriptor, 1);
                            c = '\t';
                            break;
                        case 2:
                            iE2 = cVarB.e(serialDescriptor, 2);
                            i |= 4;
                            c = '\t';
                            break;
                        case 3:
                            l6 = (Long) cVarB.y(serialDescriptor, 3, i0.a, l6);
                            i |= 8;
                            c = '\t';
                            break;
                        case 4:
                            num6 = (Integer) cVarB.y(serialDescriptor, 4, X.a, num6);
                            i |= 16;
                            c = '\t';
                            break;
                        case 5:
                            str9 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str9);
                            i |= 32;
                            c = '\t';
                            break;
                        case 6:
                            jD7 = cVarB.d(serialDescriptor, 6);
                            i |= 64;
                            c = '\t';
                            break;
                        case 7:
                            num8 = (Integer) cVarB.y(serialDescriptor, 7, X.a, num8);
                            i |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            c = '\t';
                            break;
                        case 8:
                            str11 = (String) cVarB.y(serialDescriptor, 8, Y0.a, str11);
                            i |= 256;
                            c = '\t';
                            break;
                        case 9:
                            l5 = (Long) cVarB.y(serialDescriptor, 9, i0.a, l5);
                            i |= 512;
                            c = '\t';
                            break;
                        case 10:
                            jD8 = cVarB.d(serialDescriptor, 10);
                            i |= 1024;
                            c = '\t';
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            str10 = (String) cVarB.y(serialDescriptor, 11, Y0.a, str10);
                            i |= 2048;
                            c = '\t';
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            strH4 = cVarB.h(serialDescriptor, 12);
                            i |= 4096;
                            c = '\t';
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            strH5 = cVarB.h(serialDescriptor, 13);
                            i |= 8192;
                            c = '\t';
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            strH6 = cVarB.h(serialDescriptor, 14);
                            i |= Op.c.DELETED_ALL_CHAT_TYPE;
                            c = '\t';
                            break;
                        case 15:
                            num7 = (Integer) cVarB.y(serialDescriptor, 15, X.a, num7);
                            i |= Op.c.OPENLINK_ILLEGAL_BLIND;
                            c = '\t';
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i2 = iE2;
                str = str9;
                num = num6;
                l = l6;
                j = jD5;
                num2 = num7;
                str2 = str10;
                l2 = l5;
                num3 = num8;
                str3 = str11;
                str4 = strH4;
                str5 = strH5;
                strH = strH6;
                j2 = jD6;
                j3 = jD7;
                j4 = jD8;
            }
            int i3 = i;
            cVarB.c(serialDescriptor);
            return new ChatLog(i3, j2, j, i2, l, num, str, j3, num3, str3, l2, j4, str2, str4, str5, strH, num2, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatLog value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ChatLog.x(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = i0.a;
            KSerializer<?> kSerializer2 = X.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializer3 = Y0.a;
            return new KSerializer[]{kSerializer, kSerializer, kSerializer2, kSerializerU, kSerializerU2, Ny0.a.u(kSerializer3), kSerializer, Ny0.a.u(kSerializer2), Ny0.a.u(kSerializer3), Ny0.a.u(kSerializer), kSerializer, Ny0.a.u(kSerializer3), kSerializer3, kSerializer3, kSerializer3, Ny0.a.u(kSerializer2)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Parcelable.Creator<ChatLog> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChatLog createFromParcel(Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new ChatLog(parcel.readLong(), parcel.readLong(), parcel.readInt(), 0L, parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readLong(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, 8, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatLog[] newArray(int i) {
            return new ChatLog[i];
        }
    }

    public /* synthetic */ ChatLog(int i, long j, long j2, int i2, Long l, Integer num, String str, long j3, Integer num2, String str2, Long l2, long j4, String str3, String str4, String str5, String str6, Integer num3, T0 t0) {
        if (29767 != (i & 29767)) {
            E0.b(i, 29767, a.a.getDescriptor());
        }
        this.chatId = j;
        this.id = j2;
        this.type = i2;
        this.authorId = 0L;
        this.message = "";
        if ((i & 8) == 0) {
            this.threadId = null;
        } else {
            this.threadId = l;
        }
        if ((i & 16) == 0) {
            this.scope = null;
        } else {
            this.scope = num;
        }
        if ((i & 32) == 0) {
            this.attachment = null;
        } else {
            this.attachment = str;
        }
        this.sendAt = j3;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.referer = null;
        } else {
            this.referer = num2;
        }
        if ((i & 256) == 0) {
            this.supplement = null;
        } else {
            this.supplement = str2;
        }
        if ((i & 512) == 0) {
            this.prevId = null;
        } else {
            this.prevId = l2;
        }
        this.msgId = j4;
        if ((i & 2048) == 0) {
            this.encMessage = null;
        } else {
            this.encMessage = str3;
        }
        this.encAuthorId = str4;
        this.securedKey = str5;
        this.iv = str6;
        if ((i & Op.c.OPENLINK_ILLEGAL_BLIND) == 0) {
            this.revision = null;
        } else {
            this.revision = num3;
        }
    }

    public static final JSONObject v(ChatLog chatLog) {
        String str = chatLog.supplement;
        if (str == null || StringsKt__StringsKt.z0(str)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(chatLog.supplement);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public static final JSONObject w(Lazy<? extends JSONObject> lazy) {
        return (JSONObject) lazy.getValue();
    }

    @JvmStatic
    public static final /* synthetic */ void x(ChatLog self, d output, SerialDescriptor serialDesc) {
        output.s(serialDesc, 0, self.chatId);
        output.s(serialDesc, 1, self.id);
        output.l(serialDesc, 2, self.type);
        if (output.o(serialDesc, 3) || self.threadId != null) {
            output.z(serialDesc, 3, i0.a, self.threadId);
        }
        if (output.o(serialDesc, 4) || self.scope != null) {
            output.z(serialDesc, 4, X.a, self.scope);
        }
        if (output.o(serialDesc, 5) || self.attachment != null) {
            output.z(serialDesc, 5, Y0.a, self.attachment);
        }
        output.s(serialDesc, 6, self.sendAt);
        if (output.o(serialDesc, 7) || self.referer != null) {
            output.z(serialDesc, 7, X.a, self.referer);
        }
        if (output.o(serialDesc, 8) || self.supplement != null) {
            output.z(serialDesc, 8, Y0.a, self.supplement);
        }
        if (output.o(serialDesc, 9) || self.prevId != null) {
            output.z(serialDesc, 9, i0.a, self.prevId);
        }
        output.s(serialDesc, 10, self.msgId);
        if (output.o(serialDesc, 11) || self.encMessage != null) {
            output.z(serialDesc, 11, Y0.a, self.encMessage);
        }
        output.n(serialDesc, 12, self.encAuthorId);
        output.n(serialDesc, 13, self.securedKey);
        output.n(serialDesc, 14, self.iv);
        if (!output.o(serialDesc, 15) && self.revision == null) {
            return;
        }
        output.z(serialDesc, 15, X.a, self.revision);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEncAuthorId() {
        return this.encAuthorId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEncMessage() {
        return this.encMessage;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLog)) {
            return false;
        }
        ChatLog chatLog = (ChatLog) other;
        return this.chatId == chatLog.chatId && this.id == chatLog.id && this.type == chatLog.type && this.authorId == chatLog.authorId && Intrinsics.e(this.message, chatLog.message) && Intrinsics.e(this.threadId, chatLog.threadId) && Intrinsics.e(this.scope, chatLog.scope) && Intrinsics.e(this.attachment, chatLog.attachment) && this.sendAt == chatLog.sendAt && Intrinsics.e(this.referer, chatLog.referer) && Intrinsics.e(this.supplement, chatLog.supplement) && Intrinsics.e(this.prevId, chatLog.prevId) && this.msgId == chatLog.msgId && Intrinsics.e(this.encMessage, chatLog.encMessage) && Intrinsics.e(this.encAuthorId, chatLog.encAuthorId) && Intrinsics.e(this.securedKey, chatLog.securedKey) && Intrinsics.e(this.iv, chatLog.iv) && Intrinsics.e(this.revision, chatLog.revision);
    }

    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.chatId) * 31) + Long.hashCode(this.id)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.authorId)) * 31) + this.message.hashCode()) * 31;
        Long l = this.threadId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.scope;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.attachment;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.sendAt)) * 31;
        Integer num2 = this.referer;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.supplement;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.prevId;
        int iHashCode7 = (((iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31) + Long.hashCode(this.msgId)) * 31;
        String str3 = this.encMessage;
        int iHashCode8 = (((((((iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.encAuthorId.hashCode()) * 31) + this.securedKey.hashCode()) * 31) + this.iv.hashCode()) * 31;
        Integer num3 = this.revision;
        return iHashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getIv() {
        return this.iv;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSecuredKey() {
        return this.securedKey;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getSendAt() {
        return this.sendAt;
    }

    public final void l(String str) {
        this.attachment = str;
    }

    public final void m(String str) {
        Intrinsics.j(str, "<set-?>");
        this.encAuthorId = str;
    }

    public final void q(String str) {
        this.encMessage = str;
    }

    public String toString() {
        return "ChatLog(chatId=" + this.chatId + ", id=" + this.id + ", type=" + this.type + ", authorId=" + this.authorId + ", message=" + this.message + ", threadId=" + this.threadId + ", scope=" + this.scope + ", attachment=" + this.attachment + ", sendAt=" + this.sendAt + ", referer=" + this.referer + ", supplement=" + this.supplement + ", prevId=" + this.prevId + ", msgId=" + this.msgId + ", encMessage=" + this.encMessage + ", encAuthorId=" + this.encAuthorId + ", securedKey=" + this.securedKey + ", iv=" + this.iv + ", revision=" + this.revision + ")";
    }

    public final C1916c u() {
        long jCurrentTimeMillis = (Op.c.INSTANCE.b(this.type) == Op.c.Feed && Ip.a.INSTANCE.d(this.encMessage) == Ip.a.DRAWER_DELETED) ? System.currentTimeMillis() : 0L;
        Lazy lazyB = LazyKt__LazyJVMKt.b(new Function0() { // from class: kw.a
            public final Object invoke() {
                return ChatLog.v(this.C);
            }
        });
        Long lD = this.threadId;
        if (lD == null) {
            lD = e50.a.d(w(lazyB), "threadId");
        }
        Long l = lD;
        Integer numC = this.scope;
        if (numC == null) {
            numC = e50.a.c(w(lazyB), "scope");
        }
        Integer num = numC;
        DataBaseResourceCrypto dataBaseResourceCryptoA = DataBaseResourceCrypto.a.a(Long.parseLong(this.encAuthorId));
        String str = this.encMessage;
        if (str == null) {
            str = "";
        }
        String strC = dataBaseResourceCryptoA.c(str);
        String str2 = this.attachment;
        if (str2 == null) {
            str2 = "";
        }
        String strC2 = dataBaseResourceCryptoA.c(str2);
        String str3 = this.supplement;
        String strC3 = dataBaseResourceCryptoA.c(str3 != null ? str3 : "");
        ChatLogVField chatLogVField = new ChatLogVField(dataBaseResourceCryptoA.d(), "WarehouseRestore", z0.n(System.currentTimeMillis()), this.revision);
        b.a aVar = Ry0.b.d;
        aVar.a();
        return new C1916c(null, this.id, Integer.valueOf(this.type), this.chatId, l, num, Long.valueOf(Long.parseLong(this.encAuthorId)), strC, strC2, Long.valueOf(this.sendAt), Long.valueOf(jCurrentTimeMillis), null, this.prevId, this.referer, strC3, aVar.b(ChatLogVField.INSTANCE.serializer(), chatLogVField));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.j(dest, "dest");
        dest.writeLong(this.chatId);
        dest.writeLong(this.id);
        dest.writeInt(this.type);
        dest.writeString(this.message);
        Long l = this.threadId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        Integer num = this.scope;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.attachment);
        dest.writeLong(this.sendAt);
        Integer num2 = this.referer;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.supplement);
        Long l2 = this.prevId;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
        dest.writeLong(this.msgId);
        dest.writeString(this.encMessage);
        dest.writeString(this.encAuthorId);
        dest.writeString(this.securedKey);
        dest.writeString(this.iv);
        Integer num3 = this.revision;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
    }

    public ChatLog(long j, long j2, int i, long j3, String str, Long l, Integer num, String str2, long j4, Integer num2, String str3, Long l2, long j5, String str4, String str5, String str6, String str7, Integer num3) {
        Intrinsics.j(str, "message");
        Intrinsics.j(str5, "encAuthorId");
        Intrinsics.j(str6, "securedKey");
        Intrinsics.j(str7, "iv");
        this.chatId = j;
        this.id = j2;
        this.type = i;
        this.authorId = j3;
        this.message = str;
        this.threadId = l;
        this.scope = num;
        this.attachment = str2;
        this.sendAt = j4;
        this.referer = num2;
        this.supplement = str3;
        this.prevId = l2;
        this.msgId = j5;
        this.encMessage = str4;
        this.encAuthorId = str5;
        this.securedKey = str6;
        this.iv = str7;
        this.revision = num3;
    }

    public /* synthetic */ ChatLog(long j, long j2, int i, long j3, String str, Long l, Integer num, String str2, long j4, Integer num2, String str3, Long l2, long j5, String str4, String str5, String str6, String str7, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, i, (i2 & 8) != 0 ? 0L : j3, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : l, (i2 & 64) != 0 ? null : num, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str2, j4, (i2 & 512) != 0 ? null : num2, (i2 & 1024) != 0 ? null : str3, (i2 & 2048) != 0 ? null : l2, j5, (i2 & 8192) != 0 ? null : str4, str5, str6, str7, (i2 & 131072) != 0 ? null : num3);
    }
}
