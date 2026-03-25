package com.kakao.talk.activity;

import kotlin.Metadata;

/* JADX INFO: compiled from: RecentExcludeIntentFilterActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/activity/RecentExcludeIntentFilterActivity;", "Lcom/kakao/talk/activity/f;", "<init>", "()V", "", "X5", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentExcludeIntentFilterActivity extends f {
    @Override // com.kakao.talk.activity.f
    public boolean X5() {
        return (getIntent().getFlags() & 1048576) == 0;
    }
}
