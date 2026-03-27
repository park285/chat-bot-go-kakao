package com.kakao.talk.drawer.model.chatlog;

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
import Qy0.i0;
import Sz0.t;
import bL.w;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import com.kakao.talk.util.i;
import iq.EnumC2825b;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DrawerBackupChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b>\b\u0087\b\u0018\u0000 d2\u00020\u0001:\u00021dB\u0091\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015B\u0011\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0014\u0010\u0018B\u009f\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0014\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010%\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u0010/\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010\u001f\u001a\u0004\b3\u00104R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u00102\u0012\u0004\b7\u0010\u001f\u001a\u0004\b6\u00104R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u00108\u0012\u0004\b:\u0010\u001f\u001a\u0004\b9\u0010-R \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u00102\u0012\u0004\b<\u0010\u001f\u001a\u0004\b;\u00104R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\b@\u0010\u001f\u001a\u0004\b?\u0010+R\"\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u0010B\u0012\u0004\bE\u0010\u001f\u001a\u0004\bC\u0010DR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bF\u0010G\u0012\u0004\bJ\u0010\u001f\u001a\u0004\bH\u0010IR \u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bK\u0010>\u0012\u0004\bM\u0010\u001f\u001a\u0004\bL\u0010+R \u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u00108\u0012\u0004\bP\u0010\u001f\u001a\u0004\bO\u0010-R \u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u00108\u0012\u0004\bS\u0010\u001f\u001a\u0004\bR\u0010-R \u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bT\u0010>\u0012\u0004\bV\u0010\u001f\u001a\u0004\bU\u0010+R \u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bW\u00102\u0012\u0004\bY\u0010\u001f\u001a\u0004\bX\u00104R.\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bZ\u0010[\u0012\u0004\b`\u0010\u001f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\ba\u0010B\u0012\u0004\bc\u0010\u001f\u001a\u0004\bb\u0010D¨\u0006e"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "", "", "logId", "chatId", "", "type", "authorId", "", "message", "scope", "threadId", "attachment", "sendAt", "referer", "supplement", "prevId", "", "urls", "revision", "<init>", "(JJIJLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;IILjava/lang/String;JLjava/util/List;Ljava/lang/Integer;)V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "(Lcom/kakao/talk/db/model/chatlog/c;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJJIJLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;IILjava/lang/String;JLjava/util/List;Ljava/lang/Integer;LQy0/T0;)V", "", "c", "()V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "d", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "b", "()Z", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getLogId", "()J", "getLogId$annotations", "getChatId", "getChatId$annotations", "I", "getType", "getType$annotations", "getAuthorId", "getAuthorId$annotations", "e", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "f", "Ljava/lang/Integer;", "getScope", "()Ljava/lang/Integer;", "getScope$annotations", "g", "Ljava/lang/Long;", "getThreadId", "()Ljava/lang/Long;", "getThreadId$annotations", "h", "getAttachment", "getAttachment$annotations", "i", "getSendAt", "getSendAt$annotations", "j", "getReferer", "getReferer$annotations", "k", "getSupplement", "getSupplement$annotations", "l", "getPrevId", "getPrevId$annotations", "m", "Ljava/util/List;", "getUrls", "()Ljava/util/List;", "setUrls", "(Ljava/util/List;)V", "getUrls$annotations", "n", "getRevision", "getRevision$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class DrawerBackupChatLog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int o = 8;

    @JvmField
    public static final KSerializer<Object>[] p = {null, null, null, null, null, null, null, null, null, null, null, null, new f<>(Y0.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long authorId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer scope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Long threadId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String attachment;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final int sendAt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int referer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String supplement;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final long prevId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public List<String> urls;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Integer revision;

    /* JADX INFO: compiled from: DrawerBackupChatLog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerBackupChatLog> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerBackupChatLog.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/chatlog/DrawerBackupChatLog;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerBackupChatLog> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.chatlog.DrawerBackupChatLog", aVar, 14);
            j0.p("logId", false);
            j0.p("chatId", false);
            j0.p("type", false);
            j0.p("authorId", false);
            j0.p("message", true);
            j0.p("scope", true);
            j0.p("threadId", true);
            j0.p("attachment", true);
            j0.p("sendAt", false);
            j0.p("referer", false);
            j0.p("supplement", true);
            j0.p("prevId", false);
            j0.p("urls", true);
            j0.p("revision", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerBackupChatLog deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            Long l;
            String str;
            Integer num;
            List list;
            Integer num2;
            long j;
            String str2;
            String str3;
            int i2;
            int i3;
            int i4;
            long j2;
            long j3;
            long j4;
            char c;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = DrawerBackupChatLog.p;
            int i5 = 10;
            int i6 = 9;
            char c2 = 5;
            String strH = null;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                long jD2 = cVarB.d(serialDescriptor, 1);
                int iE = cVarB.e(serialDescriptor, 2);
                long jD3 = cVarB.d(serialDescriptor, 3);
                String strH2 = cVarB.h(serialDescriptor, 4);
                X x = X.a;
                Integer num3 = (Integer) cVarB.y(serialDescriptor, 5, x, (Object) null);
                Long l2 = (Long) cVarB.y(serialDescriptor, 6, i0.a, (Object) null);
                String strH3 = cVarB.h(serialDescriptor, 7);
                int iE2 = cVarB.e(serialDescriptor, 8);
                int iE3 = cVarB.e(serialDescriptor, 9);
                String strH4 = cVarB.h(serialDescriptor, 10);
                long jD4 = cVarB.d(serialDescriptor, 11);
                list = (List) cVarB.s(serialDescriptor, 12, cVarArr[12], (Object) null);
                num = (Integer) cVarB.y(serialDescriptor, 13, x, (Object) null);
                i = 16383;
                str3 = strH4;
                i2 = iE3;
                str2 = strH3;
                l = l2;
                num2 = num3;
                str = strH2;
                i3 = iE2;
                i4 = iE;
                j2 = jD4;
                j3 = jD;
                j4 = jD3;
                j = jD2;
            } else {
                long jD5 = 0;
                boolean z = true;
                Long l3 = null;
                Integer num4 = null;
                List list2 = null;
                String strH5 = null;
                String strH6 = null;
                int i7 = 0;
                int iE4 = 0;
                int iE5 = 0;
                int iE6 = 0;
                long jD6 = 0;
                long jD7 = 0;
                long jD8 = 0;
                Integer num5 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            c = c2;
                            z = false;
                            c2 = c;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 0:
                            c = c2;
                            jD7 = cVarB.d(serialDescriptor, 0);
                            i7 |= 1;
                            c2 = c;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 1:
                            c = c2;
                            jD5 = cVarB.d(serialDescriptor, 1);
                            i7 |= 2;
                            c2 = c;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 2:
                            c = c2;
                            iE6 = cVarB.e(serialDescriptor, 2);
                            i7 |= 4;
                            c2 = c;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 3:
                            c = c2;
                            jD8 = cVarB.d(serialDescriptor, 3);
                            i7 |= 8;
                            c2 = c;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 4:
                            strH = cVarB.h(serialDescriptor, 4);
                            i7 |= 16;
                            c2 = c2;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 5:
                            c = 5;
                            num5 = (Integer) cVarB.y(serialDescriptor, 5, X.a, num5);
                            i7 |= 32;
                            c2 = c;
                            i5 = 10;
                            i6 = 9;
                            break;
                        case 6:
                            l3 = (Long) cVarB.y(serialDescriptor, 6, i0.a, l3);
                            i7 |= 64;
                            i5 = 10;
                            c2 = 5;
                            break;
                        case 7:
                            strH5 = cVarB.h(serialDescriptor, 7);
                            i7 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            c2 = 5;
                            break;
                        case 8:
                            iE5 = cVarB.e(serialDescriptor, 8);
                            i7 |= 256;
                            c2 = 5;
                            break;
                        case 9:
                            iE4 = cVarB.e(serialDescriptor, i6);
                            i7 |= 512;
                            c2 = 5;
                            break;
                        case 10:
                            strH6 = cVarB.h(serialDescriptor, i5);
                            i7 |= 1024;
                            c2 = 5;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            jD6 = cVarB.d(serialDescriptor, 11);
                            i7 |= 2048;
                            c2 = 5;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            list2 = (List) cVarB.s(serialDescriptor, 12, cVarArr[12], list2);
                            i7 |= 4096;
                            c2 = 5;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            num4 = (Integer) cVarB.y(serialDescriptor, 13, X.a, num4);
                            i7 |= 8192;
                            c2 = 5;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                i = i7;
                l = l3;
                str = strH;
                num = num4;
                list = list2;
                num2 = num5;
                j = jD5;
                str2 = strH5;
                str3 = strH6;
                i2 = iE4;
                i3 = iE5;
                i4 = iE6;
                j2 = jD6;
                j3 = jD7;
                j4 = jD8;
            }
            cVarB.c(serialDescriptor);
            return new DrawerBackupChatLog(i, j3, j, i4, j4, str, num2, l, str2, i3, i2, str3, j2, list, num, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerBackupChatLog value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerBackupChatLog.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = DrawerBackupChatLog.p;
            KSerializer<?> kSerializer = i0.a;
            KSerializer<?> kSerializer2 = X.a;
            KSerializer<?> kSerializerU = Ny0.a.u(kSerializer2);
            KSerializer<?> kSerializerU2 = Ny0.a.u(kSerializer);
            KSerializer<?> kSerializer3 = kSerializerArr[12];
            KSerializer<?> kSerializerU3 = Ny0.a.u(kSerializer2);
            Y0 y0 = Y0.a;
            return new KSerializer[]{kSerializer, kSerializer, kSerializer2, kSerializer, y0, kSerializerU, kSerializerU2, y0, kSerializer2, kSerializer2, y0, kSerializer, kSerializer3, kSerializerU3};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ DrawerBackupChatLog(int i, long j, long j2, int i2, long j3, String str, Integer num, Long l, String str2, int i3, int i4, String str3, long j4, List list, Integer num2, T0 t0) {
        if (2831 != (i & 2831)) {
            E0.b(i, 2831, a.a.getDescriptor());
        }
        this.logId = j;
        this.chatId = j2;
        this.type = i2;
        this.authorId = j3;
        if ((i & 16) == 0) {
            this.message = "";
        } else {
            this.message = str;
        }
        if ((i & 32) == 0) {
            this.scope = null;
        } else {
            this.scope = num;
        }
        if ((i & 64) == 0) {
            this.threadId = null;
        } else {
            this.threadId = l;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.attachment = "";
        } else {
            this.attachment = str2;
        }
        this.sendAt = i3;
        this.referer = i4;
        if ((i & 1024) == 0) {
            this.supplement = "";
        } else {
            this.supplement = str3;
        }
        this.prevId = j4;
        this.urls = (i & 4096) == 0 ? CollectionsKt.emptyList() : list;
        this.revision = (i & 8192) == 0 ? 0 : num2;
    }

    @JvmStatic
    public static final /* synthetic */ void d(DrawerBackupChatLog self, d output, SerialDescriptor serialDesc) {
        Integer num;
        p[] pVarArr = p;
        output.s(serialDesc, 0, self.logId);
        output.s(serialDesc, 1, self.chatId);
        output.l(serialDesc, 2, self.type);
        output.s(serialDesc, 3, self.authorId);
        if (output.o(serialDesc, 4) || !Intrinsics.e(self.message, "")) {
            output.n(serialDesc, 4, self.message);
        }
        if (output.o(serialDesc, 5) || self.scope != null) {
            output.z(serialDesc, 5, X.a, self.scope);
        }
        if (output.o(serialDesc, 6) || self.threadId != null) {
            output.z(serialDesc, 6, i0.a, self.threadId);
        }
        if (output.o(serialDesc, 7) || !Intrinsics.e(self.attachment, "")) {
            output.n(serialDesc, 7, self.attachment);
        }
        output.l(serialDesc, 8, self.sendAt);
        output.l(serialDesc, 9, self.referer);
        if (output.o(serialDesc, 10) || !Intrinsics.e(self.supplement, "")) {
            output.n(serialDesc, 10, self.supplement);
        }
        output.s(serialDesc, 11, self.prevId);
        if (output.o(serialDesc, 12) || !Intrinsics.e(self.urls, CollectionsKt.emptyList())) {
            output.B(serialDesc, 12, pVarArr[12], self.urls);
        }
        if (output.o(serialDesc, 13) || (num = self.revision) == null || num.intValue() != 0) {
            output.z(serialDesc, 13, X.a, self.revision);
        }
    }

    public final boolean b() {
        if (Op.c.INSTANCE.b(this.type) != Op.c.Text) {
            return false;
        }
        return t.D(this.message) > 500 || t.f(this.message, "\n") >= 50;
    }

    public final void c() {
        if (!w.e(Op.c.INSTANCE.b(this.type)) || t.r(this.attachment) || Intrinsics.e(this.attachment, "null")) {
            return;
        }
        if (!b() || this.message.length() <= 3999) {
            try {
                JSONObject jSONObject = new JSONObject(this.attachment);
                if (jSONObject.has("urls")) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
                    ArrayList arrayList = new ArrayList();
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (i.N(jSONArrayOptJSONArray.optString(i))) {
                                arrayList.add(jSONArrayOptJSONArray.optString(i));
                            }
                        }
                    }
                    this.urls = arrayList;
                    return;
                }
            } catch (Exception unused) {
            }
            Set setB = w.b(this.message);
            if (setB.isEmpty()) {
                return;
            }
            this.urls = CollectionsKt.toList(setB);
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerBackupChatLog)) {
            return false;
        }
        DrawerBackupChatLog drawerBackupChatLog = (DrawerBackupChatLog) other;
        return this.logId == drawerBackupChatLog.logId && this.chatId == drawerBackupChatLog.chatId && this.type == drawerBackupChatLog.type && this.authorId == drawerBackupChatLog.authorId && Intrinsics.e(this.message, drawerBackupChatLog.message) && Intrinsics.e(this.scope, drawerBackupChatLog.scope) && Intrinsics.e(this.threadId, drawerBackupChatLog.threadId) && Intrinsics.e(this.attachment, drawerBackupChatLog.attachment) && this.sendAt == drawerBackupChatLog.sendAt && this.referer == drawerBackupChatLog.referer && Intrinsics.e(this.supplement, drawerBackupChatLog.supplement) && this.prevId == drawerBackupChatLog.prevId && Intrinsics.e(this.urls, drawerBackupChatLog.urls) && Intrinsics.e(this.revision, drawerBackupChatLog.revision);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.logId) * 31) + Long.hashCode(this.chatId)) * 31) + Integer.hashCode(this.type)) * 31) + Long.hashCode(this.authorId)) * 31) + this.message.hashCode()) * 31;
        Integer num = this.scope;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.threadId;
        int iHashCode3 = (((((((((((((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + this.attachment.hashCode()) * 31) + Integer.hashCode(this.sendAt)) * 31) + Integer.hashCode(this.referer)) * 31) + this.supplement.hashCode()) * 31) + Long.hashCode(this.prevId)) * 31) + this.urls.hashCode()) * 31;
        Integer num2 = this.revision;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "DrawerBackupChatLog(logId=" + this.logId + ", chatId=" + this.chatId + ", type=" + this.type + ", authorId=" + this.authorId + ", message=" + this.message + ", scope=" + this.scope + ", threadId=" + this.threadId + ", attachment=" + this.attachment + ", sendAt=" + this.sendAt + ", referer=" + this.referer + ", supplement=" + this.supplement + ", prevId=" + this.prevId + ", urls=" + this.urls + ", revision=" + this.revision + ")";
    }

    public DrawerBackupChatLog(long j, long j2, int i, long j3, String str, Integer num, Long l, String str2, int i2, int i3, String str3, long j4, List<String> list, Integer num2) {
        Intrinsics.j(str, "message");
        Intrinsics.j(str2, "attachment");
        Intrinsics.j(str3, "supplement");
        Intrinsics.j(list, "urls");
        this.logId = j;
        this.chatId = j2;
        this.type = i;
        this.authorId = j3;
        this.message = str;
        this.scope = num;
        this.threadId = l;
        this.attachment = str2;
        this.sendAt = i2;
        this.referer = i3;
        this.supplement = str3;
        this.prevId = j4;
        this.urls = list;
        this.revision = num2;
    }

    public /* synthetic */ DrawerBackupChatLog(long j, long j2, int i, long j3, String str, Integer num, Long l, String str2, int i2, int i3, String str3, long j4, List list, Integer num2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, i, j3, (i4 & 16) != 0 ? "" : str, (i4 & 32) != 0 ? null : num, (i4 & 64) != 0 ? null : l, (i4 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? "" : str2, i2, i3, (i4 & 1024) != 0 ? "" : str3, j4, (i4 & 4096) != 0 ? CollectionsKt.emptyList() : list, (i4 & 8192) != 0 ? 0 : num2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DrawerBackupChatLog(com.kakao.talk.db.model.chatlog.c cVar) {
        Intrinsics.j(cVar, "chatLog");
        long id = cVar.getId();
        long chatRoomId = cVar.getChatRoomId();
        int type = cVar.getType();
        long userId = cVar.getUserId();
        String strP = cVar.p();
        String attachment = cVar.getAttachment();
        String str = attachment == null ? "" : attachment;
        int createdAt = cVar.getCreatedAt();
        int referer = cVar.getReferer();
        String supplement = cVar.getSupplement();
        String str2 = supplement == null ? "" : supplement;
        long prevId = cVar.getPrevId();
        int iS = cVar.v.s();
        this(id, chatRoomId, type, userId, strP, Integer.valueOf(cVar.getScope()), cVar.s1(), str, createdAt, referer, str2, prevId, (List) null, Integer.valueOf(iS), 4096, (DefaultConstructorMarker) null);
        c();
    }
}
