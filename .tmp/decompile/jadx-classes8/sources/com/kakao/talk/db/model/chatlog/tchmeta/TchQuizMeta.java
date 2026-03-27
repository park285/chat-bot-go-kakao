package com.kakao.talk.db.model.chatlog.tchmeta;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.J;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.c0;
import Qy0.i0;
import com.kakao.talk.db.model.chatlog.tchmeta.TchChatLogMeta;
import iq.EnumC2825b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: TchQuizMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b \b\u0007\u0018\u0000 <2\u00020\u0001:\u0002=<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u008d\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0002\u0010\u0018J'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 R(\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010\u0003\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010)\u0012\u0004\b.\u0010\u0003\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010/\u0012\u0004\b3\u0010\u0003\u001a\u0004\b!\u00100\"\u0004\b1\u00102R*\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010)\u0012\u0004\b5\u0010\u0003\u001a\u0004\b(\u0010+\"\u0004\b4\u0010-R6\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b1\u00106\u0012\u0004\b;\u0010\u0003\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006>"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta;", "<init>", "()V", "", "seen0", "", "chatLogId", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;", "type", "", "serviceId", "messageId", "", "needRefresh", "jsonString", "isActive", "totalCount", "selected", "terminatedAt", "", "itemCounts", "LQy0/T0;", "serializationConstructorMarker", "(IJLcom/kakao/talk/db/model/chatlog/tchmeta/TchChatLogMeta$b;Ljava/lang/String;JZLjava/lang/String;ZLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/Map;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "n", "(Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "i", "Z", "l", "()Z", "setActive", "(Z)V", "isActive$annotations", "j", "Ljava/lang/Long;", "k", "()Ljava/lang/Long;", "setTotalCount", "(Ljava/lang/Long;)V", "getTotalCount$annotations", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "m", "(Ljava/lang/Integer;)V", "getSelected$annotations", "setTerminatedAt", "getTerminatedAt$annotations", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "setItemCounts", "(Ljava/util/Map;)V", "getItemCounts$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TchQuizMeta extends TchChatLogMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    @JvmField
    public static final KSerializer<Object>[] o = {null, J.c("com.kakao.talk.db.model.chatlog.tchmeta.TchChatLogMeta.Type", TchChatLogMeta.b.values()), null, null, null, null, null, null, null, null, new c0<>(Y0.a, X.a)};

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean isActive;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Long totalCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Integer selected;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Long terminatedAt;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Map<String, Integer> itemCounts;

    /* JADX INFO: compiled from: TchQuizMeta.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<TchQuizMeta> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ TchQuizMeta(int i, long j, TchChatLogMeta.b bVar, String str, long j2, boolean z, String str2, boolean z2, Long l, Integer num, Long l2, Map map, T0 t0) {
        super(i, j, bVar, str, j2, z, str2, t0);
        this.isActive = (i & 64) == 0 ? true : z2;
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.totalCount = null;
        } else {
            this.totalCount = l;
        }
        if ((i & 256) == 0) {
            this.selected = null;
        } else {
            this.selected = num;
        }
        if ((i & 512) == 0) {
            this.terminatedAt = null;
        } else {
            this.terminatedAt = l2;
        }
        if ((i & 1024) == 0) {
            this.itemCounts = null;
        } else {
            this.itemCounts = map;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void n(TchQuizMeta self, d output, SerialDescriptor serialDesc) {
        TchChatLogMeta.g(self, output, serialDesc);
        p[] pVarArr = o;
        if (output.o(serialDesc, 6) || !self.isActive) {
            output.m(serialDesc, 6, self.isActive);
        }
        if (output.o(serialDesc, 7) || self.totalCount != null) {
            output.z(serialDesc, 7, i0.a, self.totalCount);
        }
        if (output.o(serialDesc, 8) || self.selected != null) {
            output.z(serialDesc, 8, X.a, self.selected);
        }
        if (output.o(serialDesc, 9) || self.terminatedAt != null) {
            output.z(serialDesc, 9, i0.a, self.terminatedAt);
        }
        if (!output.o(serialDesc, 10) && self.itemCounts == null) {
            return;
        }
        output.z(serialDesc, 10, pVarArr[10], self.itemCounts);
    }

    public final Map<String, Integer> h() {
        return this.itemCounts;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Long getTerminatedAt() {
        return this.terminatedAt;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Long getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public final void m(Integer num) {
        this.selected = num;
    }

    public TchQuizMeta() {
        this.isActive = true;
    }
}
