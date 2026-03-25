package ry0;

import Vv0.b;
import com.kakao.talk.drawer.expiring.ExpiringMediaWorkManager;
import ry0.C3127g;
import ry0.InterfaceC1576a;

/* JADX INFO: renamed from: Vt.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaWorkManager_MembersInjector.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C1161m implements b<ExpiringMediaWorkManager> {
    public static void a(ExpiringMediaWorkManager expiringMediaWorkManager, InterfaceC1576a interfaceC1576a) {
        expiringMediaWorkManager.alarmLogRepository = interfaceC1576a;
    }

    public static void b(ExpiringMediaWorkManager expiringMediaWorkManager, C3127g c3127g) {
        expiringMediaWorkManager.configRepository = c3127g;
    }
}
