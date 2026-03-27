package Cy0;

import android.os.Bundle;
import androidx.lifecycle.X;
import androidx.lifecycle.a;
import androidx.lifecycle.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.InterfaceC2882d;
import w90.b;
import w90.f;

/* JADX INFO: compiled from: PayOAuthClientViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lc90/x;", "Landroidx/lifecycle/a;", "Lj90/a;", "repository", "Lw90/f;", "getKakaoToken", "Lw90/b;", "getKakaoAuthCode", "Lk90/d;", "storageV2", "Lx5/f;", "owner", "Landroid/os/Bundle;", "defaultArgs", "<init>", "(Lj90/a;Lw90/f;Lw90/b;Lk90/d;Lx5/f;Landroid/os/Bundle;)V", "Landroidx/lifecycle/i0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/X;", "handle", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/X;)Landroidx/lifecycle/i0;", "b", "Lj90/a;", "c", "Lw90/f;", "d", "Lw90/b;", "e", "Lk90/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class x extends a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final j90.a repository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final f getKakaoToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final b getKakaoAuthCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC2882d storageV2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(j90.a aVar, f fVar, b bVar, InterfaceC2882d interfaceC2882d, x5.f fVar2, Bundle bundle) {
        super(fVar2, bundle);
        Intrinsics.j(aVar, "repository");
        Intrinsics.j(fVar, "getKakaoToken");
        Intrinsics.j(bVar, "getKakaoAuthCode");
        Intrinsics.j(interfaceC2882d, "storageV2");
        Intrinsics.j(fVar2, "owner");
        this.repository = aVar;
        this.getKakaoToken = fVar;
        this.getKakaoAuthCode = bVar;
        this.storageV2 = interfaceC2882d;
    }

    public <T extends i0> T create(String key, Class<T> modelClass, X handle) {
        Intrinsics.j(key, "key");
        Intrinsics.j(modelClass, "modelClass");
        Intrinsics.j(handle, "handle");
        return new com.kakaopay.account.sdk.client.b(handle, this.repository, this.getKakaoAuthCode, this.getKakaoToken, this.storageV2);
    }
}
