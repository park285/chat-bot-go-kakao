package kw;

import Ry0.b;
import com.kakao.talk.drawer.warehouse.repository.api.data.Permission;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;", "b", "(Ljava/lang/String;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;", "a", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/Permission;)Ljava/lang/String;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h {
    public static final String a(Permission permission) {
        Intrinsics.j(permission, "<this>");
        b.a aVar = Ry0.b.d;
        aVar.a();
        return aVar.b(Permission.INSTANCE.serializer(), permission);
    }

    public static final Permission b(String str) {
        Intrinsics.j(str, "<this>");
        try {
            b.a aVar = Ry0.b.d;
            aVar.a();
            return (Permission) aVar.c(Permission.INSTANCE.serializer(), str);
        } catch (Exception unused) {
            return new Permission((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
        }
    }
}
