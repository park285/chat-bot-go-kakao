package ry0;

import W80.h;
import android.os.Bundle;
import androidx.lifecycle.X;
import androidx.lifecycle.a;
import androidx.lifecycle.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x5.f;

/* JADX INFO: compiled from: PayAccountSwitchingViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0012\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"LX80/E1;", "Landroidx/lifecycle/a;", "Lx5/f;", "owner", "Landroid/os/Bundle;", "defaultArgs", "LW80/h;", "repository", "<init>", "(Lx5/f;Landroid/os/Bundle;LW80/h;)V", "Landroidx/lifecycle/i0;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/X;", "handle", "create", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/X;)Landroidx/lifecycle/i0;", "b", "LW80/h;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E1 extends a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final h repository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E1(f fVar, Bundle bundle, h hVar) {
        super(fVar, bundle);
        Intrinsics.j(fVar, "owner");
        Intrinsics.j(hVar, "repository");
        this.repository = hVar;
    }

    public <T extends i0> T create(String key, Class<T> modelClass, X handle) {
        Intrinsics.j(key, "key");
        Intrinsics.j(modelClass, "modelClass");
        Intrinsics.j(handle, "handle");
        return new com.kakaopay.account.sameci.switching.presentation.h(handle, this.repository);
    }
}
