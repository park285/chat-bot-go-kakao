package com.kakao.talk.core.user.data.remote.model;

import My0.o;
import My0.p;
import Py0.d;
import Qr.w;
import Qy0.T0;
import Qy0.f;
import Qy0.i0;
import com.kakao.talk.core.user.data.remote.model.UserDto;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: DiffResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\u0017\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0002\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0019\u0010\u001aR(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8FX\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001c\u0010\u001eR(\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u001d\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\u001e¨\u0006#"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;", "", "<init>", "()V", "", "seen0", "", "totalCount", "", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "addedFriends", "deletedIds", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "J", "getTotalCount", "()J", "getTotalCount$annotations", "b", "Ljava/util/List;", "()Ljava/util/List;", "getAddedFriends$annotations", "c", "getDeletedIds$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class DiffResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    @JvmField
    public static final KSerializer<Object>[] e = {null, new f<>(UserDto.a.a), new f<>(i0.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long totalCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<UserDto> addedFriends;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<Long> deletedIds;

    /* JADX INFO: compiled from: DiffResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/DiffResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/DiffResponse;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DiffResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DiffResponse() {
    }

    @JvmStatic
    public static final /* synthetic */ void d(DiffResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = e;
        if (output.o(serialDesc, 0) || self.totalCount != 0) {
            output.s(serialDesc, 0, self.totalCount);
        }
        if (output.o(serialDesc, 1) || self.b() != null) {
            output.z(serialDesc, 1, pVarArr[1], self.b());
        }
        if (!output.o(serialDesc, 2) && self.deletedIds == null) {
            return;
        }
        output.z(serialDesc, 2, pVarArr[2], self.deletedIds);
    }

    public final List<UserDto> b() {
        List<UserDto> list = this.addedFriends;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((UserDto) obj).getUserType() != w.Deactivated.getValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<Long> c() {
        return this.deletedIds;
    }

    public /* synthetic */ DiffResponse(int i, long j, List list, List list2, T0 t0) {
        this.totalCount = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.addedFriends = null;
        } else {
            this.addedFriends = list;
        }
        if ((i & 4) == 0) {
            this.deletedIds = null;
        } else {
            this.deletedIds = list2;
        }
    }
}
