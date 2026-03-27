package ry0;

import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ur.J, reason: case insensitive filesystem */
/* JADX INFO: compiled from: VolumeUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/content/Context;", "", "streamType", "", "a", "(Landroid/content/Context;I)V", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1073J {
    public static final void a(Context context, int i) {
        Intrinsics.j(context, "<this>");
        Object systemService = context.getSystemService("notification");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        if (((NotificationManager) systemService).getCurrentInterruptionFilter() == 1) {
            Object systemService2 = context.getSystemService("audio");
            Intrinsics.h(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
            try {
                ((AudioManager) systemService2).adjustStreamVolume(i, 0, 1);
            } catch (SecurityException unused) {
            }
        }
    }
}
