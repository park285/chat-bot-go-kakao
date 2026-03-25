package com.kakao.talk.drawer.warehouse.repository.api.response;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import com.kakao.talk.drawer.warehouse.repository.api.response.RequestHostableMember;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: CheckMembersResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002\u001e(B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR(\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010$\u0012\u0004\b'\u0010#\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/CheckMembersResponse;", "", "", "", "hostableMemberIds", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/RequestHostableMember;", "requestedHostableMember", "<init>", "(Ljava/util/List;Lcom/kakao/talk/drawer/warehouse/repository/api/response/RequestHostableMember;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/util/List;Lcom/kakao/talk/drawer/warehouse/repository/api/response/RequestHostableMember;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/drawer/warehouse/repository/api/response/CheckMembersResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "getHostableMemberIds$annotations", "()V", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/RequestHostableMember;", "c", "()Lcom/kakao/talk/drawer/warehouse/repository/api/response/RequestHostableMember;", "getRequestedHostableMember$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckMembersResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @JvmField
    public static final KSerializer<Object>[] d = {new f<>(Y0.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<String> hostableMemberIds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final RequestHostableMember requestedHostableMember;

    /* JADX INFO: compiled from: CheckMembersResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/CheckMembersResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/CheckMembersResponse;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CheckMembersResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckMembersResponse() {
        this((List) null, (RequestHostableMember) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    @JvmStatic
    public static final /* synthetic */ void d(CheckMembersResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = d;
        if (output.o(serialDesc, 0) || self.hostableMemberIds != null) {
            output.z(serialDesc, 0, pVarArr[0], self.hostableMemberIds);
        }
        if (!output.o(serialDesc, 1) && self.requestedHostableMember == null) {
            return;
        }
        output.z(serialDesc, 1, RequestHostableMember.a.a, self.requestedHostableMember);
    }

    public final List<String> b() {
        return this.hostableMemberIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RequestHostableMember getRequestedHostableMember() {
        return this.requestedHostableMember;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckMembersResponse)) {
            return false;
        }
        CheckMembersResponse checkMembersResponse = (CheckMembersResponse) other;
        return Intrinsics.e(this.hostableMemberIds, checkMembersResponse.hostableMemberIds) && Intrinsics.e(this.requestedHostableMember, checkMembersResponse.requestedHostableMember);
    }

    public int hashCode() {
        List<String> list = this.hostableMemberIds;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        RequestHostableMember requestHostableMember = this.requestedHostableMember;
        return iHashCode + (requestHostableMember != null ? requestHostableMember.hashCode() : 0);
    }

    public String toString() {
        return "CheckMembersResponse(hostableMemberIds=" + this.hostableMemberIds + ", requestedHostableMember=" + this.requestedHostableMember + ")";
    }

    public /* synthetic */ CheckMembersResponse(int i, List list, RequestHostableMember requestHostableMember, T0 t0) {
        if ((i & 1) == 0) {
            this.hostableMemberIds = null;
        } else {
            this.hostableMemberIds = list;
        }
        if ((i & 2) == 0) {
            this.requestedHostableMember = null;
        } else {
            this.requestedHostableMember = requestHostableMember;
        }
    }

    public CheckMembersResponse(List<String> list, RequestHostableMember requestHostableMember) {
        this.hostableMemberIds = list;
        this.requestedHostableMember = requestHostableMember;
    }

    public /* synthetic */ CheckMembersResponse(List list, RequestHostableMember requestHostableMember, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : requestHostableMember);
    }
}
