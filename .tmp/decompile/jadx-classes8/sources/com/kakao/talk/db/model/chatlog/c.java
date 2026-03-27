package com.kakao.talk.db.model.chatlog;

import IZ.B1;
import IZ.C;
import Ip.a;
import L00.T1;
import L00.Y0;
import Op.c;
import Rm.a;
import android.net.Uri;
import android.webkit.URLUtil;
import as.ChatLogEntityWithDeleted;
import com.kakao.talk.application.App;
import com.kakao.talk.chat.ChatMessage;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.drawer.DrawerFeature;
import com.kakao.talk.loco.net.model.feed.helper.ModifiedChatLog;
import com.kakao.talk.manager.ShareManager;
import com.kakao.talk.manager.send.sending.ChatSendingLog;
import com.kakao.talk.net.retrofit.service.newscrap.model.ScrapMessagePreviewResponse;
import com.kakao.talk.secret.LocoCipherHelper;
import com.kakao.talk.util.DataBaseResourceCrypto;
import cs.C1916c;
import cs.D;
import dL.l;
import eA.C1938i;
import eq.Response;
import java.io.File;
import java.lang.reflect.Constructor;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Future;
import jp.EnumC2843a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import org.json.JSONException;
import org.json.JSONObject;
import ry0.C0800d;
import ry0.C0989d;
import ry0.C2603J0;
import ry0.C2730t;
import ry0.C2780c0;
import ry0.C2804o0;
import wn.UniversalViewData;
import zf.i0;
import zf.p1;

/* JADX INFO: compiled from: ChatLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u0000 ´\u00022\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0002µ\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010\"J\u0015\u0010.\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u001b¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001bH\u0016¢\u0006\u0004\b0\u0010\"J\u000f\u00101\u001a\u00020)H\u0016¢\u0006\u0004\b1\u0010+J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u00103J\u0015\u00106\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u001b¢\u0006\u0004\b6\u0010/J\u000f\u00107\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u0010\u0011J\u001f\u0010:\u001a\u00020\f2\u0006\u00108\u001a\u00020\u00062\b\b\u0002\u00109\u001a\u00020\u0006¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b<\u0010\u0011J!\u0010=\u001a\u00020\f2\u0006\u00108\u001a\u00020\u00062\b\b\u0002\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010;J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>H\u0016¢\u0006\u0004\b@\u0010AJ\u0011\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020E0>H\u0016¢\u0006\u0004\bF\u0010AJ\u000f\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bH\u0010IJ\u0011\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bM\u00103J\u0015\u0010O\u001a\b\u0012\u0004\u0012\u00020N0>H\u0016¢\u0006\u0004\bO\u0010AJ\u000f\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0012H\u0014¢\u0006\u0004\bS\u0010\u0004J\u000f\u0010T\u001a\u00020\fH\u0016¢\u0006\u0004\bT\u0010\u0011J\u000f\u0010U\u001a\u00020\fH\u0016¢\u0006\u0004\bU\u0010\u0011J\u0011\u0010V\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020PH\u0016¢\u0006\u0004\bX\u0010RJ\u0019\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020PH\u0016¢\u0006\u0004\b\\\u0010RJ\u001a\u0010_\u001a\u00020\u00062\b\u0010^\u001a\u0004\u0018\u00010]H\u0096\u0002¢\u0006\u0004\b_\u0010`J\u0018\u0010a\u001a\u00020P2\u0006\u0010^\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00062\u0006\u0010c\u001a\u00020\u0002H\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0012H\u0014¢\u0006\u0004\bf\u0010\u0004J\u000f\u0010g\u001a\u00020\u0012H\u0004¢\u0006\u0004\bg\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u00103J\r\u0010h\u001a\u00020\u0006¢\u0006\u0004\bh\u00103J\r\u0010i\u001a\u00020\u0006¢\u0006\u0004\bi\u00103J\u000f\u0010j\u001a\u00020\fH\u0016¢\u0006\u0004\bj\u0010\u0011J\u000f\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bk\u00103J\u0011\u0010l\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bl\u0010\u0011J\r\u0010m\u001a\u00020\u0006¢\u0006\u0004\bm\u00103J\u000f\u0010n\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u00103J\u000f\u0010o\u001a\u00020\u0012H\u0016¢\u0006\u0004\bo\u0010\u0004J\u000f\u0010p\u001a\u00020\u0012H\u0016¢\u0006\u0004\bp\u0010\u0004J\u0019\u0010s\u001a\u00020\u00062\b\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020\u0006H\u0016¢\u0006\u0004\bu\u00103J\u001f\u0010v\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020P2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u0012¢\u0006\u0004\bx\u0010\u0004J\u001f\u0010y\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020P2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\by\u0010wJ\u0015\u0010{\u001a\u00020\u00062\u0006\u0010z\u001a\u00020\u0006¢\u0006\u0004\b{\u0010|J\r\u0010}\u001a\u00020\u0006¢\u0006\u0004\b}\u00103J\r\u0010~\u001a\u00020\u0006¢\u0006\u0004\b~\u00103J\r\u0010\u007f\u001a\u00020\u0006¢\u0006\u0004\b\u007f\u00103J\u000f\u0010\u0080\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0080\u0001\u00103J\u000f\u0010\u0081\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0081\u0001\u00103J\u000f\u0010\u0082\u0001\u001a\u00020\u0006¢\u0006\u0005\b\u0082\u0001\u00103J\u0011\u0010\u0083\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0083\u0001\u00103R\u0018\u0010\u0085\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010\u0084\u0001R0\u0010\u001a\u001a\u00020P2\u0007\u0010\u0086\u0001\u001a\u00020P8\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0083\u0001\u001a\u0005\b\u0088\u0001\u0010R\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010-\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bd\u0010\u0084\u0001R\u0018\u00105\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0084\u0001R4\u0010\r\u001a\u0004\u0018\u00010\f2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\u0017\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0005\b\u0091\u0001\u0010\u0011\"\u0006\b\u0092\u0001\u0010\u0093\u0001R4\u0010\u0015\u001a\u0004\u0018\u00010\f2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010\f8\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\b\u0083\u0001\u0010\u0090\u0001\u001a\u0005\b\u0094\u0001\u0010\u0011\"\u0006\b\u0095\u0001\u0010\u0093\u0001R)\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u0084\u0001\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010W\"\u0005\b\u0098\u0001\u0010\u0017R\u0019\u0010\u009b\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0083\u0001R(\u0010¡\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0005\b\u009e\u0001\u00103\"\u0006\b\u009f\u0001\u0010 \u0001R\u0017\u00101\u001a\u00030¢\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R(\u0010¦\u0001\u001a\u00020\u001b2\u0007\u0010\u0086\u0001\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bK\u0010\u0084\u0001\u001a\u0005\b¥\u0001\u0010\"R*\u0010¬\u0001\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b2\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R)\u0010¯\u0001\u001a\u00020\u00062\u0007\u0010\u0086\u0001\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b\u00ad\u0001\u0010\u009d\u0001\u001a\u0005\b®\u0001\u00103R'\u0010²\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bn\u0010\u009d\u0001\u001a\u0005\b°\u0001\u00103\"\u0006\b±\u0001\u0010 \u0001R/\u0010µ\u0001\u001a\u00020\u001b2\u0007\u0010\u0086\u0001\u001a\u00020\u001b8\u0016@TX\u0096\u000e¢\u0006\u0015\n\u0005\bM\u0010\u0084\u0001\u001a\u0005\b³\u0001\u0010\"\"\u0005\b´\u0001\u0010/R!\u0010»\u0001\u001a\u00030¶\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R'\u0010¿\u0001\u001a\u00020\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¼\u0001\u0010\u0084\u0001\u001a\u0005\b½\u0001\u0010\"\"\u0005\b¾\u0001\u0010/R0\u0010Â\u0001\u001a\u00020P2\u0007\u0010\u0086\u0001\u001a\u00020P8\u0016@TX\u0096\u000e¢\u0006\u0016\n\u0005\b4\u0010\u0083\u0001\u001a\u0005\bÀ\u0001\u0010R\"\u0006\bÁ\u0001\u0010\u008a\u0001R*\u0010Ê\u0001\u001a\u00030Ã\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Î\u0001\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bË\u0001\u0010\u0090\u0001\u001a\u0005\bÌ\u0001\u0010\u0011\"\u0006\bÍ\u0001\u0010\u0093\u0001R(\u0010Ò\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÏ\u0001\u0010\u009d\u0001\u001a\u0005\bÐ\u0001\u00103\"\u0006\bÑ\u0001\u0010 \u0001R(\u0010Ö\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b#\u0010\u0083\u0001\u001a\u0005\bÔ\u0001\u0010R\"\u0006\bÕ\u0001\u0010\u008a\u0001R*\u0010Û\u0001\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u009d\u0001\u0010×\u0001\u001a\u0005\bØ\u0001\u0010$\"\u0006\bÙ\u0001\u0010Ú\u0001R+\u0010á\u0001\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R\u001f\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0019\u0010ê\u0001\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u001a\u0010ì\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010ë\u0001R\u0018\u0010í\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bk\u0010\u009d\u0001R\u001e\u0010î\u0001\u001a\b\u0012\u0004\u0012\u00020N0>8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010ã\u0001R/\u0010ò\u0001\u001a\u0005\u0018\u00010ï\u00012\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010ï\u00018\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bs\u0010ð\u0001\u001a\u0006\bå\u0001\u0010ñ\u0001R\u0013\u0010ô\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bó\u0001\u00103R\u0013\u0010ö\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\bõ\u0001\u00103R\u0013\u0010ø\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b÷\u0001\u00103R\u0013\u0010ú\u0001\u001a\u00020P8F¢\u0006\u0007\u001a\u0005\bù\u0001\u0010RR\u0016\u0010ý\u0001\u001a\u0004\u0018\u00010Y8F¢\u0006\b\u001a\u0006\bû\u0001\u0010ü\u0001R\u0013\u0010ÿ\u0001\u001a\u00020P8F¢\u0006\u0007\u001a\u0005\bþ\u0001\u0010RR\u0013\u0010\u0081\u0002\u001a\u00020P8F¢\u0006\u0007\u001a\u0005\b\u0080\u0002\u0010RR\u0015\u0010\u0083\u0002\u001a\u0004\u0018\u00010\f8F¢\u0006\u0007\u001a\u0005\b\u0082\u0002\u0010\u0011R\u0016\u0010\u0086\u0002\u001a\u0004\u0018\u00010P8F¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0016\u0010\u0088\u0002\u001a\u0004\u0018\u00010P8F¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010\u0085\u0002R\u0017\u0010\u008b\u0002\u001a\u0005\u0018\u00010\u0089\u00028F¢\u0006\b\u001a\u0006\bè\u0001\u0010\u008a\u0002R\u0016\u0010\u008d\u0002\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0002\u0010\"R\u0018\u0010\u008f\u0002\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0002\u0010\u0011R\u0016\u0010\u0091\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0002\u0010\u0011R\u0016\u0010\u0093\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0002\u0010\u0011R\u0018\u0010\u0095\u0002\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0002\u0010\u0011R\u0018\u0010\u0097\u0002\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0002\u0010\u0011R\u0018\u0010\u0099\u0002\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0002\u0010\u0011R\u0015\u0010\u009b\u0002\u001a\u0004\u0018\u00010\f8F¢\u0006\u0007\u001a\u0005\b\u009a\u0002\u0010\u0011R\u0019\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0018\u0010 \u0002\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0002\u0010\u0011R\u0019\u0010¢\u0002\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0002\u0010\u009d\u0002R\u0017\u0010¦\u0002\u001a\u0005\u0018\u00010£\u00028F¢\u0006\b\u001a\u0006\b¤\u0002\u0010¥\u0002R\u001a\u0010ª\u0002\u001a\u0005\u0018\u00010§\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¨\u0002\u0010©\u0002R\u0016\u0010¬\u0002\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0002\u00103R\u0016\u0010®\u0002\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0002\u00103R\u0018\u0010°\u0002\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0002\u0010\u0011R\u0016\u0010±\u0002\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010\u0011R\u0013\u0010³\u0002\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b²\u0002\u0010\u0011¨\u0006¶\u0002"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/c;", "", "Lzf/i0;", "<init>", "()V", "Lkotlin/Function0;", "", "isValidScope", "Lhp/t;", "chatRoom", "Z1", "(Lkotlin/jvm/functions/Function0;Lhp/t;)Z", "", "message", "E0", "(Ljava/lang/String;)Ljava/lang/String;", "d1", "()Ljava/lang/String;", "", "D1", "Lorg/json/JSONObject;", "attachment", "t2", "(Lorg/json/JSONObject;)V", "Ljava/io/File;", "f", "type", "", "B0", "(Ljava/io/File;Ljava/lang/String;)J", "X1", "(Lhp/t;)Z", "a2", "getId", "()J", "Y", "()Ljava/lang/Long;", "LhM/a;", "g1", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F0", "LOp/c;", "C", "()LOp/c;", "getChatRoomId", "chatRoomId", "i2", "(J)V", "getUserId", "v", "O", "()Z", "U", "userId", "u2", "B", "narrative", "maskSpoiler", "W0", "(ZZ)Ljava/lang/String;", "k1", "G0", "", "Lcom/kakao/talk/chat/mention/Mention;", "g", "()Ljava/util/List;", "Lcom/kakao/talk/chat/mention/AllMention;", "d", "()Lcom/kakao/talk/chat/mention/AllMention;", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "y", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "o", "()Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "N", "()Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "R", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "getSpoilers", "", "n", "()I", "x0", "p", "r", "t", "()Lorg/json/JSONObject;", "e", "Lcom/kakao/talk/db/model/Friend;", "f1", "(Lhp/t;)Lcom/kakao/talk/db/model/Friend;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "D0", "(Lcom/kakao/talk/db/model/chatlog/c;)I", "target", "F", "(Lzf/i0;)Z", "F1", "E1", "c2", "C1", "toString", "B1", "h", "A1", "Q", "C0", "A0", "Ljp/a;", "chatRoomType", "Q1", "(Ljp/a;)Z", "k", "d2", "(ILjava/lang/String;)V", "y0", "z0", "isClientTimeChanged", "N1", "(Z)Z", "R1", "G1", "O1", "I1", "W1", "S1", "I", "J", "id", "value", "D", "w1", "s2", "(I)V", "E", "LOp/c;", "chatMessageType", "G", "H", "Ljava/lang/String;", "h1", "l2", "(Ljava/lang/String;)V", "H0", "f2", "Lorg/json/JSONObject;", "z1", "set_attachmentJson", "_attachmentJson", "K", "createdAt", "L", "Z", "P1", "setHint", "(Z)V", "isHint", "Lhs/o0;", "M", "Lhs/o0;", "L0", "clientMessageId", "Ljava/lang/Boolean;", "getNotDecoded", "()Ljava/lang/Boolean;", "setNotDecoded", "(Ljava/lang/Boolean;)V", "notDecoded", "P", "T1", "isNotDecoded", "U1", "m2", "isNotDecryptable", "l1", "n2", "prevId", "LRP/c;", "S", "Lkotlin/Lazy;", "o1", "()LRP/c;", "scrapManager", "T", "V0", "k2", "deletedAt", "m1", "o2", "referer", "LOp/a;", "V", "LOp/a;", "J0", "()LOp/a;", "h2", "(LOp/a;)V", "chatRefererType", "W", "r1", "q2", "supplement", "X", "O0", "j2", "contentChanged", "LOp/b;", "n1", "p2", "scope", "Ljava/lang/Long;", "s1", "r2", "(Ljava/lang/Long;)V", "threadId", "LhM/a;", "I0", "()LhM/a;", "g2", "(LhM/a;)V", "chatLogTag", "i1", "Ljava/util/List;", "mentions", "x1", "Lcom/kakao/talk/chat/mention/AllMention;", "allMention", "y1", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "emojiAttachment", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "aiChatBotCommandAttachment", "markdown", "spoilers", "Lcom/kakao/talk/net/retrofit/service/newscrap/model/ScrapMessagePreviewResponse;", "Lcom/kakao/talk/net/retrofit/service/newscrap/model/ScrapMessagePreviewResponse;", "()Lcom/kakao/talk/net/retrofit/service/newscrap/model/ScrapMessagePreviewResponse;", "universalScrapData", "M1", "isEmptyThreadId", "L1", "isDeleted", "K1", "isCoveredBySafeBot", "j1", "originalType", "e1", "()Lcom/kakao/talk/db/model/Friend;", "member", "c1", "localThumbnailWidth", "b1", "localThumbnailHeight", "a1", "linkifyId", "Z0", "()Ljava/lang/Integer;", "linkifyEventId", "Y0", "linkifyEventCount", "Lwn/j;", "()Lwn/j;", "universalScrapViewData", "T0", "contentSize", "K0", "checkSum", "j", "contentRelayToken", "R0", "contentRelayKageToken", "Q0", "contentFileKey", "u1", "thumbnailFileKey", "p1", "spriteconIconUrl", "q1", "spriteconUrl", "t1", "()Ljava/io/File;", "thumbnailFile", "v1", "thumbnailUrl", "P0", "contentFile", "Landroid/net/Uri;", "U0", "()Landroid/net/Uri;", "contentUri", "Lcom/kakao/talk/secret/LocoCipherHelper$a;", "S0", "()Lcom/kakao/talk/secret/LocoCipherHelper$a;", "contentSecretInfo", "H1", "isAlimtalk", "J1", "isBrandtalk", "M0", "clipBoardText", "notifyReceiveKey", "N0", "comment", "V1", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class c implements Comparable<c>, i0 {

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int X1 = 8;

    /* JADX INFO: renamed from: A1, reason: from kotlin metadata */
    public AiChatBotCommandAttachment aiChatBotCommandAttachment;

    /* JADX INFO: renamed from: B1, reason: from kotlin metadata */
    public boolean markdown;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public long id;

    /* JADX INFO: renamed from: C1, reason: from kotlin metadata */
    public List<Spoiler> spoilers;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public int type;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Op.c chatMessageType;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public long chatRoomId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public long userId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public String message;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public String attachment;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public JSONObject _attachmentJson;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public int createdAt;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean isHint;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    @JvmField
    public final C2804o0 v;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public long clientMessageId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public Boolean notDecoded;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public boolean isNotDecoded;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public boolean isNotDecryptable;

    /* JADX INFO: renamed from: Q1, reason: from kotlin metadata */
    public ScrapMessagePreviewResponse universalScrapData;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public long prevId;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Lazy scrapManager;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public long deletedAt;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public int referer;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public Op.a chatRefererType;

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    public hM.a chatLogTag;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public String supplement;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public boolean contentChanged;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public int scope;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public Long threadId;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    public List<Mention> mentions;

    /* JADX INFO: renamed from: x1, reason: from kotlin metadata */
    public AllMention allMention;

    /* JADX INFO: renamed from: y1, reason: from kotlin metadata */
    public EmojiAttachment emojiAttachment;

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ×\u0001\u0010$\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00122\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010!\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020\f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b$\u0010%J\u0095\u0001\u0010(\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020\u0012*\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b&\u0010.J\u0015\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u0002032\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b5\u00106J/\u00109\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u001f\u001a\u0002072\u0006\u00108\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b9\u0010:J)\u0010=\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010<\u001a\u00020\fH\u0007¢\u0006\u0004\b=\u0010>J%\u0010C\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u001f\u001a\u000207¢\u0006\u0004\bC\u0010DJ%\u0010F\u001a\u00020\u00062\u0006\u0010@\u001a\u00020E2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u001f\u001a\u000207¢\u0006\u0004\bF\u0010GJ'\u0010J\u001a\u00020\u00062\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u000207¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020H2\u0006\u0010\u001f\u001a\u000207¢\u0006\u0004\bM\u0010NJ%\u0010R\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020P2\u0006\u0010#\u001a\u00020\u0012¢\u0006\u0004\bR\u0010SJ%\u0010T\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020P2\u0006\u0010#\u001a\u00020\u0012¢\u0006\u0004\bT\u0010SJ\u0015\u0010U\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,¢\u0006\u0004\bU\u0010.J\u008f\u0001\u0010W\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020\f¢\u0006\u0004\bW\u0010XJ\u0015\u0010[\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b_\u0010^J\u0017\u0010`\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b`\u0010^J\u0017\u0010a\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\ba\u0010^J\u0017\u0010b\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bb\u0010^J\u0017\u0010c\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bc\u0010^J\u0017\u0010d\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bd\u0010^J\u0017\u0010e\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\be\u0010^J\u0017\u0010f\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bf\u0010^J\u0017\u0010g\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bg\u0010^J\u0017\u0010h\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bh\u0010^J\u0017\u0010i\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bi\u0010^J\u0017\u0010j\u001a\u00020\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bj\u0010^J!\u0010l\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u00062\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\u001d2\b\u0010k\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bn\u0010^J\u0015\u0010o\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u0006¢\u0006\u0004\bo\u0010^J\u0015\u0010p\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u0006¢\u0006\u0004\bp\u0010^J\u0017\u0010r\u001a\u00020\u00122\b\u0010q\u001a\u0004\u0018\u000103¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020\u00122\b\u0010q\u001a\u0004\u0018\u000103¢\u0006\u0004\bt\u0010s¨\u0006u"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/c$a;", "", "<init>", "()V", "LOp/c;", "messageType", "Lcom/kakao/talk/db/model/chatlog/c;", "s", "(LOp/c;)Lcom/kakao/talk/db/model/chatlog/c;", "", "id", "chatRoomId", "", "type", "userId", "LOp/b;", "scope", "threadId", "", "attachment", "message", "createdAt", "clientMessageId", "Lhs/c0;", "encodedChatLogData", "prevId", "referer", "supplement", "msgTtl", "", "isDecoded", "originType", "subOriginType", "invisible", "modifyRevision", "modifyLog", "F", "(JJIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;IJLhs/c0;JILjava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;ZILjava/lang/String;)Lcom/kakao/talk/db/model/chatlog/c;", "v", "deletedAt", "D", "(Ljava/lang/String;JJIJJLjava/lang/String;Ljava/lang/String;IJJILjava/lang/String;ILjava/lang/Long;)Lcom/kakao/talk/db/model/chatlog/c;", "L", "(Ljava/lang/String;)Ljava/lang/String;", "Lcs/c;", "chatLogEntity", "(Lcs/c;)Lcom/kakao/talk/db/model/chatlog/c;", "Lcs/D;", "recentSentFileEntity", "w", "(Lcs/D;)Lcom/kakao/talk/db/model/chatlog/c;", "Lorg/json/JSONObject;", "jsonObject", "A", "(Lorg/json/JSONObject;Z)Lcom/kakao/talk/db/model/chatlog/c;", "Ljq/d;", "subType", "z", "(Lorg/json/JSONObject;Ljq/d;Ljava/lang/String;Z)Lcom/kakao/talk/db/model/chatlog/c;", "chatLogId", "createAt", "r", "(JLOp/c;I)Lcom/kakao/talk/db/model/chatlog/c;", "Leq/P2;", "writeResponse", "Lcom/kakao/talk/manager/send/sending/ChatSendingLog;", "sendingLog", "y", "(Leq/P2;Lcom/kakao/talk/manager/send/sending/ChatSendingLog;Ljq/d;)Lcom/kakao/talk/db/model/chatlog/c;", "Leq/Q1;", "x", "(Leq/Q1;Lcom/kakao/talk/manager/send/sending/ChatSendingLog;Ljq/d;)Lcom/kakao/talk/db/model/chatlog/c;", "Lcq/d;", "chatLog", "u", "(Lcq/d;ZLjq/d;)Lcom/kakao/talk/db/model/chatlog/c;", "locoChatLog", "t", "(Lcq/d;Ljq/d;)Lcom/kakao/talk/db/model/chatlog/c;", "originChatLog", "Lcom/kakao/talk/loco/net/model/feed/helper/ModifiedChatLog;", "modifiedChatLog", "I", "(Lcom/kakao/talk/db/model/chatlog/c;Lcom/kakao/talk/loco/net/model/feed/helper/ModifiedChatLog;Ljava/lang/String;)Lcom/kakao/talk/db/model/chatlog/c;", "J", "C", "revision", "E", "(JJIJILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;IJJLjava/lang/Integer;Ljava/lang/String;ZI)Lcom/kakao/talk/db/model/chatlog/c;", "Las/n;", "chatLogEntityWithDeleted", "H", "(Las/n;)Lcom/kakao/talk/db/model/chatlog/c;", "n", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "p", "e", "m", "q", "d", "h", "g", "f", "c", "i", "k", "l", "chatLogFromDB", "M", "(Lcom/kakao/talk/db/model/chatlog/c;Lcom/kakao/talk/db/model/chatlog/c;)Z", "o", "j", "K", "attachmentJson", "b", "(Lorg/json/JSONObject;)Ljava/lang/String;", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ChatLog.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0305a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Op.c.values().length];
                try {
                    iArr[Op.c.Vote.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Op.c.VoteForOpenLink.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Op.c.Post.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Op.c.PostForOpenLink.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Op.c.ScheduleForOpenLink.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ c B(Companion companion, long j, Op.c cVar, int i, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                i = -1;
            }
            return companion.r(j, cVar, i);
        }

        public static /* synthetic */ c G(Companion companion, long j, long j2, int i, long j3, int i2, Long l, String str, String str2, int i3, long j4, C2780c0 c2780c0, long j5, int i4, String str3, Integer num, boolean z, String str4, String str5, boolean z2, int i5, String str6, int i6, Object obj) {
            return companion.F(j, j2, i, j3, i2, l, str, str2, i3, j4, (i6 & 1024) != 0 ? null : c2780c0, j5, (i6 & 4096) != 0 ? 0 : i4, (i6 & 8192) != 0 ? null : str3, (i6 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : num, z, str4, (131072 & i6) != 0 ? null : str5, (262144 & i6) != 0 ? false : z2, (524288 & i6) != 0 ? 0 : i5, (i6 & 1048576) != 0 ? null : str6);
        }

        public static /* synthetic */ boolean N(Companion companion, c cVar, c cVar2, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar2 = null;
            }
            return companion.M(cVar, cVar2);
        }

        public final c A(JSONObject jsonObject, boolean invisible) throws JSONException {
            Intrinsics.j(jsonObject, "jsonObject");
            String string = jsonObject.getString("originType");
            Intrinsics.i(string, "getString(...)");
            jq.d dVarValueOf = jq.d.valueOf(string);
            String strOptString = jsonObject.optString("subOriginType");
            Intrinsics.i(strOptString, "optString(...)");
            return z(jsonObject, dVarValueOf, strOptString, invisible);
        }

        public final c C(C1916c chatLogEntity) {
            Intrinsics.j(chatLogEntity, "chatLogEntity");
            C1916c.Companion aVar = C1916c.INSTANCE;
            int iB = aVar.b(chatLogEntity.getType());
            Op.c cVarB = Op.c.INSTANCE.b(iB);
            c cVarS = s(cVarB);
            cVarS.v.B0(chatLogEntity.getV());
            cVarS.userId = aVar.c(chatLogEntity.getUserId());
            cVarS.k2(aVar.c(chatLogEntity.getDeletedAt()));
            cVarS.l2(cVarS.E0(chatLogEntity.getMessage()));
            cVarS.f2(cVarS.E0(chatLogEntity.getAttachment()));
            cVarS.id = aVar.c(Long.valueOf(chatLogEntity.getChatLogId()));
            cVarS.s2(iB);
            cVarS.chatMessageType = cVarB;
            cVarS.chatRoomId = chatLogEntity.getChatId();
            cVarS.createdAt = aVar.d(chatLogEntity.getCreatedAt());
            cVarS.clientMessageId = aVar.c(chatLogEntity.getClientMessageId());
            cVarS.n2(aVar.c(chatLogEntity.getPrevId()));
            cVarS.o2(aVar.b(chatLogEntity.getReferer()));
            cVarS.h2(Op.a.INSTANCE.a(cVarS.getReferer()));
            cVarS.q2(cVarS.E0(chatLogEntity.getSupplement()));
            Integer numK = chatLogEntity.getScope();
            Long lM = chatLogEntity.getThreadId();
            String supplement = cVarS.getSupplement();
            if (supplement != null && !StringsKt__StringsKt.z0(supplement) && (numK == null || numK.intValue() <= 1)) {
                try {
                    JSONObject jSONObject = new JSONObject(String.valueOf(cVarS.getSupplement()));
                    Integer numC = e50.a.c(jSONObject, "scope");
                    Long lD = e50.a.d(jSONObject, "thread_id");
                    if (numC != null) {
                        if (numC.intValue() >= 1) {
                            lM = lD;
                            numK = numC;
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            cVarS.p2(Op.b.e(numK != null ? numK.intValue() : Op.b.INSTANCE.b()));
            cVarS.r2(lM);
            cVarS.E1();
            return cVarS;
        }

        public final c D(String v, long id, long chatRoomId, int type, long userId, long deletedAt, String attachment, String message, int createdAt, long clientMessageId, long prevId, int referer, String supplement, int scope, Long threadId) {
            Op.c cVarB = Op.c.INSTANCE.b(type);
            c cVarS = s(cVarB);
            cVarS.v.B0(v);
            cVarS.userId = userId;
            cVarS.p2(Op.b.e(scope));
            cVarS.r2(threadId);
            cVarS.k2(deletedAt);
            cVarS.l2(cVarS.L1() ? "" : cVarS.E0(message));
            cVarS.f2(cVarS.L1() ? "" : cVarS.E0(attachment));
            cVarS.id = id;
            cVarS.s2(type);
            cVarS.chatMessageType = cVarB;
            cVarS.chatRoomId = chatRoomId;
            cVarS.createdAt = createdAt;
            cVarS.clientMessageId = clientMessageId;
            cVarS.n2(prevId);
            cVarS.o2(referer);
            cVarS.h2(Op.a.INSTANCE.a(referer));
            cVarS.q2(cVarS.L1() ? "" : cVarS.E0(supplement));
            cVarS.E1();
            return cVarS;
        }

        public final c E(long id, long chatRoomId, int type, long userId, int scope, Long threadId, String attachment, String message, int createdAt, long clientMessageId, long prevId, Integer referer, String supplement, boolean invisible, int revision) {
            return G(this, id, chatRoomId, type, userId, scope, threadId, attachment, message, createdAt, clientMessageId, null, prevId, referer != null ? referer.intValue() : 0, supplement, null, true, "OpenChatRestore", null, invisible, revision, null, 1197056, null);
        }

        public final c F(long id, long chatRoomId, int type, long userId, int scope, Long threadId, String attachment, String message, int createdAt, long clientMessageId, C2780c0 encodedChatLogData, long prevId, int referer, String supplement, Integer msgTtl, boolean isDecoded, String originType, String subOriginType, boolean invisible, int modifyRevision, String modifyLog) {
            Op.c cVarB = Op.c.INSTANCE.b(type);
            c cVarS = s(cVarB);
            cVarS.id = id;
            cVarS.chatRoomId = chatRoomId;
            cVarS.s2(type);
            cVarS.chatMessageType = cVarB;
            cVarS.userId = userId;
            cVarS.p2(scope);
            cVarS.r2(threadId);
            cVarS.f2(attachment);
            if (message != null) {
                cVarS.l2(message);
            }
            cVarS.createdAt = createdAt;
            if (invisible) {
                cVarS.k2(System.currentTimeMillis());
            }
            cVarS.clientMessageId = clientMessageId;
            cVarS.n2(prevId);
            cVarS.o2(referer);
            cVarS.h2(Op.a.INSTANCE.a(referer));
            cVarS.q2(supplement);
            if (encodedChatLogData != null) {
                cVarS.v.a0(encodedChatLogData);
            }
            cVarS.v.p0(msgTtl);
            cVarS.v.d0(isDecoded);
            cVarS.v.r0(originType);
            cVarS.v.W();
            cVarS.v.o0(modifyRevision);
            if (modifyLog != null) {
                cVarS.v.n0(modifyLog);
            }
            if (subOriginType != null) {
                cVarS.v.A0(subOriginType);
            }
            cVarS.E1();
            return cVarS;
        }

        public final c H(ChatLogEntityWithDeleted chatLogEntityWithDeleted) {
            Intrinsics.j(chatLogEntityWithDeleted, "chatLogEntityWithDeleted");
            C1916c.Companion aVar = C1916c.INSTANCE;
            int iB = aVar.b(chatLogEntityWithDeleted.getType());
            Op.c cVarB = Op.c.INSTANCE.b(iB);
            c cVarS = s(cVarB);
            cVarS.k2(aVar.c(chatLogEntityWithDeleted.getDeletedAt()));
            cVarS.id = chatLogEntityWithDeleted.getChatLogId();
            cVarS.s2(iB);
            cVarS.chatMessageType = cVarB;
            cVarS.chatRoomId = chatLogEntityWithDeleted.getChatId();
            cVarS.n2(aVar.c(chatLogEntityWithDeleted.getPrevId()));
            cVarS.v.B0(chatLogEntityWithDeleted.getV());
            return cVarS;
        }

        public final c I(c originChatLog, ModifiedChatLog modifiedChatLog, String modifyLog) {
            Intrinsics.j(originChatLog, "originChatLog");
            Intrinsics.j(modifiedChatLog, "modifiedChatLog");
            Intrinsics.j(modifyLog, "modifyLog");
            return G(this, originChatLog.id, originChatLog.chatRoomId, originChatLog.getType(), originChatLog.userId, originChatLog.getScope(), originChatLog.s1(), modifiedChatLog.b(), modifiedChatLog.e(), originChatLog.createdAt, originChatLog.getClientMessageId(), null, originChatLog.getPrevId(), originChatLog.getReferer(), originChatLog.getSupplement(), originChatLog.v.t(), true, originChatLog.v.u(), null, false, modifiedChatLog.f(), modifyLog, 132096, null);
        }

        public final c J(c originChatLog, ModifiedChatLog modifiedChatLog, String modifyLog) {
            Intrinsics.j(originChatLog, "originChatLog");
            Intrinsics.j(modifiedChatLog, "modifiedChatLog");
            Intrinsics.j(modifyLog, "modifyLog");
            return G(this, originChatLog.id, originChatLog.chatRoomId, modifiedChatLog.g(), originChatLog.userId, originChatLog.getScope(), originChatLog.s1(), modifiedChatLog.b(), modifiedChatLog.e(), originChatLog.createdAt, originChatLog.getClientMessageId(), null, originChatLog.getPrevId(), originChatLog.getReferer(), originChatLog.getSupplement(), originChatLog.v.t(), true, originChatLog.v.u(), null, false, modifiedChatLog.f(), modifyLog, 132096, null);
        }

        public final boolean K(c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            if (chatLog.v() == Op.c.Feed) {
                if (IK.m.c.g(chatLog)) {
                    return true;
                }
                if (!n(chatLog)) {
                    return false;
                }
            }
            return !i(chatLog);
        }

        public final String L(String str) {
            String path;
            if (!URLUtil.isValidUrl(str) || str.length() <= 1 || (path = new URL(str).getPath()) == null || path.length() == 0) {
                return "";
            }
            String strSubstring = str.substring(StringsKt__StringsKt.D0(str, '/', 0, false, 6, (Object) null) + 1);
            Intrinsics.i(strSubstring, "substring(...)");
            return S40.a.c(n50.b.d(str, "SHA-256"), false, 1, (Object) null) + "/" + strSubstring;
        }

        public final boolean M(c chatLog, c chatLogFromDB) throws Exception {
            Intrinsics.j(chatLog, "chatLog");
            if (chatLogFromDB == null) {
                chatLogFromDB = com.kakao.talk.db.model.chatlog.d.Z(chatLog.getChatRoomId(), chatLog.getId());
            }
            return !o(chatLogFromDB);
        }

        public final String a(JSONObject attachmentJson) {
            if (attachmentJson == null) {
                return "";
            }
            try {
                if (attachmentJson.has("k")) {
                    String string = attachmentJson.getString("k");
                    Intrinsics.i(string, "getString(...)");
                    return string;
                }
                if (attachmentJson.has("tkh")) {
                    String string2 = attachmentJson.getString("tkh");
                    Intrinsics.i(string2, "getString(...)");
                    return string2;
                }
                if (attachmentJson.has("tk")) {
                    String string3 = attachmentJson.getString("tk");
                    Intrinsics.i(string3, "getString(...)");
                    return string3;
                }
                if (!attachmentJson.has("url")) {
                    return "";
                }
                String string4 = attachmentJson.getString("url");
                Intrinsics.i(string4, "getString(...)");
                return L(string4);
            } catch (Exception unused) {
                return "";
            }
        }

        public final String b(JSONObject attachmentJson) {
            if (attachmentJson == null) {
                return "";
            }
            try {
                if (attachmentJson.has("k")) {
                    String string = attachmentJson.getString("k");
                    Intrinsics.i(string, "getString(...)");
                    return string;
                }
                if (attachmentJson.has("tkh")) {
                    String string2 = attachmentJson.getString("tkh");
                    Intrinsics.i(string2, "getString(...)");
                    return string2;
                }
                if (attachmentJson.has("tk")) {
                    String string3 = attachmentJson.getString("tk");
                    Intrinsics.i(string3, "getString(...)");
                    return string3;
                }
                if (!attachmentJson.has("url")) {
                    return "";
                }
                String string4 = attachmentJson.getString("url");
                Intrinsics.i(string4, "getString(...)");
                return L(string4);
            } catch (Exception unused) {
                return "";
            }
        }

        public final boolean c(c chatLog) {
            return chatLog != null && chatLog.K1();
        }

        public final boolean d(c chatLog) {
            return chatLog != null && Op.c.DeletedAll == chatLog.v();
        }

        public final boolean e(c chatLog) {
            return chatLog != null && Op.c.Feed == chatLog.v() && Ip.a.DELETE_TO_ALL == Ip.a.INSTANCE.d(chatLog.getMessage());
        }

        public final boolean f(c chatLog) {
            return chatLog != null && Op.c.OpenLinkIllegalBlind == chatLog.v();
        }

        public final boolean g(c chatLog) {
            return chatLog != null && Op.c.Feed == chatLog.v() && Ip.a.OPENLINK_ILLEGAL_BLIND == Ip.a.INSTANCE.d(chatLog.getMessage());
        }

        public final boolean h(c chatLog) {
            return chatLog != null && chatLog.S1();
        }

        public final boolean i(c chatLog) {
            return chatLog != null && Op.c.Feed == chatLog.v() && Ip.a.MODIFY_MESSAGE == Ip.a.INSTANCE.d(chatLog.getMessage());
        }

        public final boolean j(c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            int i = C0305a.a[chatLog.v().ordinal()];
            return i == 1 || i == 2 || i == 3 || i == 4 || i == 5;
        }

        public final boolean k(c chatLog) {
            if (chatLog == null || chatLog.f()) {
                return false;
            }
            return chatLog.v().getValue() > Op.c.Feed.getValue() || chatLog.v().getValue() == Op.c.UNDEFINED.getValue() || d(chatLog) || IK.m.c.g(chatLog);
        }

        public final boolean l(c chatLog) {
            if (chatLog != null && chatLog.f() && chatLog.getChatRefererType() == Op.a.KAKAO_TALK_TO_ME) {
                return chatLog.v().getValue() > Op.c.Feed.getValue() || chatLog.v().getValue() == Op.c.UNDEFINED.getValue() || d(chatLog);
            }
            return false;
        }

        public final boolean m(c chatLog) {
            return chatLog != null && Op.c.Feed == chatLog.v() && Ip.a.OPENLINK_BLIND == Ip.a.INSTANCE.d(chatLog.getMessage());
        }

        public final boolean n(c chatLog) {
            if (chatLog == null || Op.c.Feed != chatLog.v()) {
                return false;
            }
            Ip.a aVar = Ip.a.OPENLINK_REWRITE_FEED;
            a.Companion eVar = Ip.a.INSTANCE;
            return aVar == eVar.d(chatLog.p()) || Ip.a.DELETE_TO_ALL == eVar.d(chatLog.getMessage()) || Ip.a.OPENLINK_ILLEGAL_BLIND == eVar.d(chatLog.p()) || Ip.a.TIMECHAT_SAFE_BOT_BLIND == eVar.d(chatLog.p()) || Ip.a.OPENLINK_BLIND == eVar.d(chatLog.p()) || Ip.a.MODIFY_MESSAGE == eVar.d(chatLog.p());
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean o(com.kakao.talk.db.model.chatlog.c r5) {
            /*
                r4 = this;
                r0 = 1
                r1 = 0
                if (r5 == 0) goto Lf
                boolean r2 = r5.L1()     // Catch: java.lang.Exception -> Ld
                if (r2 == 0) goto Lb
                goto Lf
            Lb:
                r2 = r1
                goto L10
            Ld:
                r2 = r1
                goto L30
            Lf:
                r2 = r0
            L10:
                boolean r3 = r4.p(r5)     // Catch: java.lang.Exception -> L30
                if (r3 != 0) goto L2e
                boolean r3 = r4.d(r5)     // Catch: java.lang.Exception -> L30
                if (r3 != 0) goto L2e
                boolean r3 = r4.g(r5)     // Catch: java.lang.Exception -> L30
                if (r3 != 0) goto L2e
                boolean r3 = r4.f(r5)     // Catch: java.lang.Exception -> L30
                if (r3 != 0) goto L2e
                boolean r4 = r4.m(r5)     // Catch: java.lang.Exception -> L30
                if (r4 == 0) goto L30
            L2e:
                r4 = r0
                goto L31
            L30:
                r4 = r1
            L31:
                if (r2 != 0) goto L37
                if (r4 == 0) goto L36
                goto L37
            L36:
                r0 = r1
            L37:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.c.Companion.o(com.kakao.talk.db.model.chatlog.c):boolean");
        }

        public final boolean p(c chatLog) {
            return chatLog != null && Op.c.Feed == chatLog.v() && Ip.a.OPENLINK_REWRITE_FEED == Ip.a.INSTANCE.d(chatLog.getMessage());
        }

        public final boolean q(c chatLog) {
            return chatLog != null && Op.c.Feed == chatLog.v() && Ip.a.RICH_CONTENT == Ip.a.INSTANCE.d(chatLog.getMessage());
        }

        @JvmOverloads
        public final c r(long chatLogId, Op.c type, int createAt) {
            Intrinsics.j(type, "type");
            w wVar = new w();
            wVar.id = chatLogId;
            wVar.s2(type.getValue());
            wVar.chatMessageType = Op.c.INSTANCE.b(type.getValue());
            if (createAt >= 0) {
                wVar.createdAt = createAt;
            }
            return wVar;
        }

        public final c s(Op.c messageType) {
            try {
                Constructor<? extends c> declaredConstructor = Ao.d.a(messageType).getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                c cVarNewInstance = declaredConstructor.newInstance(null);
                Intrinsics.g(cVarNewInstance);
                return cVarNewInstance;
            } catch (Throwable th) {
                throw new IllegalArgumentException(messageType + " ChatLog constructor error", th);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.kakao.talk.db.model.chatlog.c t(cq.ChatLog r36, jq.d r37) {
            /*
                Method dump skipped, instruction units count: 242
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.c.Companion.t(cq.d, jq.d):com.kakao.talk.db.model.chatlog.c");
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.kakao.talk.db.model.chatlog.c u(cq.ChatLog r32, boolean r33, jq.d r34) {
            /*
                Method dump skipped, instruction units count: 240
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.c.Companion.u(cq.d, boolean, jq.d):com.kakao.talk.db.model.chatlog.c");
        }

        public final c v(C1916c chatLogEntity) {
            Intrinsics.j(chatLogEntity, "chatLogEntity");
            String strP = chatLogEntity.getV();
            C1916c.Companion aVar = C1916c.INSTANCE;
            long jC = aVar.c(chatLogEntity.getUserId());
            Integer numK = chatLogEntity.getScope();
            int iIntValue = numK != null ? numK.intValue() : Op.b.INSTANCE.b();
            Long lM = chatLogEntity.getThreadId();
            long jC2 = aVar.c(chatLogEntity.getDeletedAt());
            String strH = chatLogEntity.getMessage();
            return D(strP, aVar.c(Long.valueOf(chatLogEntity.getChatLogId())), chatLogEntity.getChatId(), aVar.b(chatLogEntity.getType()), jC, jC2, chatLogEntity.getAttachment(), strH, aVar.d(chatLogEntity.getCreatedAt()), aVar.c(chatLogEntity.getClientMessageId()), aVar.c(chatLogEntity.getPrevId()), aVar.b(chatLogEntity.getReferer()), chatLogEntity.getSupplement(), iIntValue, lM);
        }

        public final c w(D recentSentFileEntity) {
            Intrinsics.j(recentSentFileEntity, "recentSentFileEntity");
            String v = recentSentFileEntity.getV();
            long jQ = recentSentFileEntity.q(recentSentFileEntity.getUserId());
            long jQ2 = recentSentFileEntity.q(recentSentFileEntity.getDeletedAt());
            String message = recentSentFileEntity.getMessage();
            String attachment = recentSentFileEntity.getAttachment();
            return D(v, recentSentFileEntity.q(Long.valueOf(recentSentFileEntity.getChatLogId())), recentSentFileEntity.getChatId(), recentSentFileEntity.p(recentSentFileEntity.getType()), jQ, jQ2, attachment, message, recentSentFileEntity.r(recentSentFileEntity.getCreatedAt()), recentSentFileEntity.q(recentSentFileEntity.getClientMessageId()), recentSentFileEntity.q(recentSentFileEntity.getPrevId()), recentSentFileEntity.p(recentSentFileEntity.getReferer()), recentSentFileEntity.getSupplement(), Op.b.INSTANCE.b(), null);
        }

        public final c x(Response writeResponse, ChatSendingLog sendingLog, jq.d originType) {
            Intrinsics.j(writeResponse, "writeResponse");
            Intrinsics.j(sendingLog, "sendingLog");
            Intrinsics.j(originType, "originType");
            return G(this, writeResponse.getLogId(), writeResponse.getChatId(), sendingLog.w0().getValue(), C0989d.a(Kp.b.a).getUserId(), sendingLog.m0(), sendingLog.r0(), sendingLog.t().toString(), sendingLog.f0(), writeResponse.getSendAt(), writeResponse.getMsgId(), null, writeResponse.getPrevId(), 0, null, Integer.valueOf(writeResponse.getMsgTtl()), true, originType.name(), null, false, 0, null, 1979392, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0090 A[PHI: r0
          0x0090: PHI (r0v20 java.lang.Long) = (r0v13 java.lang.Long), (r0v16 java.lang.Long) binds: [B:26:0x008e, B:32:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.kakao.talk.db.model.chatlog.c y(eq.Response r33, com.kakao.talk.manager.send.sending.ChatSendingLog r34, jq.d r35) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.c.Companion.y(eq.P2, com.kakao.talk.manager.send.sending.ChatSendingLog, jq.d):com.kakao.talk.db.model.chatlog.c");
        }

        public final c z(JSONObject jsonObject, jq.d originType, String subType, boolean invisible) throws JSONException {
            Intrinsics.j(originType, "originType");
            Intrinsics.j(subType, "subType");
            if (jsonObject == null) {
                return s(Op.c.UNDEFINED);
            }
            long j = jsonObject.getLong("logId");
            long j2 = jsonObject.getLong("chatId");
            int i = jsonObject.getInt("type");
            long j3 = jsonObject.getLong("authorId");
            int iE = Op.b.e(jsonObject.optInt("scope", Op.b.INSTANCE.b()));
            Long lD = e50.a.d(jsonObject, "threadId");
            String strOptString = jsonObject.optString("attachment");
            String strOptString2 = jsonObject.optString("message");
            Integer numC = e50.a.c(jsonObject, "sentAt");
            return G(this, j, j2, i, j3, iE, lD, strOptString, strOptString2, (numC == null && (numC = e50.a.c(jsonObject, "sendAt")) == null) ? 0 : numC.intValue(), jsonObject.optLong("msgId"), null, jsonObject.optLong("prevId"), jsonObject.optInt("referer"), jsonObject.optString("supplement"), null, true, originType.name(), subType, invisible, 0, null, 1590272, null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Op.c.values().length];
            try {
                iArr[Op.c.Leverage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Op.c.Alimtalk.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Op.c.PlusLeverage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Op.c.AnimatedEmoticon.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Op.c.Sticker.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Op.c.Avatar.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Op.c.AnimatedSticker.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Op.c.AnimatedStickerEx.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Op.c.Spritecon.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.db.model.chatlog.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004¨\u0006\f"}, d2 = {"com/kakao/talk/db/model/chatlog/c$c", "Lcom/kakao/talk/secret/LocoCipherHelper$a;", "", "a", "()Ljava/lang/String;", "secretKey", "", "b", "()J", "messageId", "getHash", "hash", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0306c implements LocoCipherHelper.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;

        public C0306c(String str, long j, String str2) {
            this.a = str;
            this.b = j;
            this.c = str2;
        }

        public String a() {
            String str = this.a;
            Intrinsics.g(str);
            return str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public long getB() {
            return this.b;
        }

        public String getHash() {
            String str = this.c;
            Intrinsics.g(str);
            return str;
        }
    }

    /* JADX INFO: compiled from: ChatLog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.db.model.chatlog.ChatLog", f = "ChatLog.kt", l = {281}, m = "getMemoChatTag")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return c.this.g1(this);
        }
    }

    public c() {
        boolean zG;
        C2804o0 c2804o0 = new C2804o0();
        this.v = c2804o0;
        Boolean bool = this.notDecoded;
        if (bool != null) {
            zG = bool.booleanValue();
        } else {
            zG = c2804o0.G();
            this.notDecoded = Boolean.valueOf(zG);
        }
        this.isNotDecoded = zG;
        this.scrapManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: hs.a
            public final Object invoke() {
                return c.e2(this.C);
            }
        });
        this.chatRefererType = Op.a.UNDEFINED;
        this.scope = Op.b.INSTANCE.b();
        this.mentions = CollectionsKt.emptyList();
        this.emojiAttachment = new EmojiAttachment(0, 0, (List) null, 7, (DefaultConstructorMarker) null);
        this.spoilers = CollectionsKt.emptyList();
    }

    public static /* synthetic */ String X0(c cVar, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getIndicatorMessage");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return cVar.W0(z, z2);
    }

    public static final boolean Y1(c cVar) {
        Object objB;
        Long l = cVar.threadId;
        if ((l != null ? l.longValue() : 0L) != 0) {
            return false;
        }
        try {
            Result.Companion companion = Result.D;
            Long lD = e50.a.d(new JSONObject(cVar.supplement), "threadId");
            objB = Result.b(Boolean.valueOf((lD != null ? lD.longValue() : 0L) == 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.e(objB) != null) {
            objB = Boolean.TRUE;
        }
        return ((Boolean) objB).booleanValue();
    }

    public static final boolean b2(c cVar) {
        return !Op.b.g(cVar.scope, Op.b.INSTANCE.c());
    }

    public static final RP.c e2(c cVar) {
        return new RP.c(new RP.a(cVar));
    }

    public void A0() {
        String strJ = j();
        String strValueOf = String.valueOf(getChatRoomId());
        if (strJ.length() == 0) {
            return;
        }
        XK.n nVar = XK.n.a;
        XK.g gVarB = nVar.B(strJ);
        if (gVarB != null) {
            Future futureK = gVarB.k();
            if (!futureK.isDone()) {
                futureK.cancel(true);
            }
        }
        XK.g gVarM = nVar.M(strJ);
        if (gVarM != null) {
            Future futureK2 = gVarM.k();
            if (!futureK2.isDone()) {
                futureK2.cancel(true);
            }
        }
        nVar.i(strJ, strValueOf);
    }

    public final boolean A1() {
        JSONObject jSONObject;
        if (this.chatMessageType == Op.c.Text && (jSONObject = this._attachmentJson) != null) {
            try {
                if (jSONObject.has("sd") && jSONObject.optBoolean("sd")) {
                    return true;
                }
                if (jSONObject.has("k")) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public String B() {
        String strK1 = k1();
        if (strK1 != null) {
            return strK1;
        }
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(this.chatRoomId);
        String strP = p();
        if (yM.t.D().getChatBubbleFacade().d(this)) {
            strP = yM.t.D().getChatBubbleFacade().c(strP, g()).toString();
        }
        if (!g().isEmpty() && c2730tD0 != null) {
            strP = Ao.k.A(new ChatMessage(p(), g(), (List) null, (AiChatBotCommandAttachment.Shortcut) null, getAllMention(), getSpoilers(), 12, (DefaultConstructorMarker) null), false, O3.q(c2730tD0), c2730tD0, false, false, false, 48, null).toString();
        }
        return (!Q() || strP.length() <= 500) ? strP : Y0.t(strP, Bo.g.k(strP, y(), 500)).toString();
    }

    public final long B0(File f, String type) {
        long length;
        if (f == null || !f.exists()) {
            length = 0;
        } else {
            length = f.length();
            f.delete();
        }
        String strJ = j();
        String strValueOf = String.valueOf(getChatRoomId());
        if (strJ.length() > 0) {
            com.kakao.talk.util.n.s(strJ, strValueOf, "genThumbnail").delete();
            com.kakao.talk.util.n.s(strJ, strValueOf, "relayThumbnail").delete();
            com.kakao.talk.util.n.s(strJ, strValueOf, "thumbnailHint").delete();
            com.kakao.talk.util.n.s(strJ, strValueOf, "decrypted").delete();
        }
        return length;
    }

    public boolean B1() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject != null) {
                if (jSONObject.has("cs")) {
                    return true;
                }
                return jSONObject.has("csh");
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public Op.c C() {
        Op.c cVar = Op.c.UNDEFINED;
        if (this.chatMessageType != Op.c.Plus) {
            return cVar;
        }
        try {
            return Op.c.INSTANCE.b(new JSONObject(getAttachment()).getInt("inlineMessageType"));
        } catch (Exception unused) {
            return Op.c.UNDEFINED;
        }
    }

    public void C0() {
        File fileP0 = P0();
        File fileT1 = t1();
        B0(fileP0, "content");
        B0(fileT1, "thumbnail");
        DrawerFeature drawerFeatureI = App.I.a().j().i();
        if (drawerFeatureI.getConfig().d()) {
            if (fileP0 != null) {
                Fs.a storageManager = drawerFeatureI.getStorageManager();
                String path = fileP0.getPath();
                Intrinsics.i(path, "getPath(...)");
                storageManager.m(path, getId(), j());
            }
            if (fileT1 != null) {
                Fs.a storageManager2 = drawerFeatureI.getStorageManager();
                String path2 = fileT1.getPath();
                Intrinsics.i(path2, "getPath(...)");
                storageManager2.c(path2, getId(), j());
            }
        }
    }

    public final boolean C1() {
        JSONObject jSONObject = get_attachmentJson();
        return jSONObject != null && jSONObject.has("universalScrapData");
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public int compareTo(c other) {
        Intrinsics.j(other, "other");
        long j = this.id;
        long j2 = other.id;
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public final void D1() {
        String strP = p();
        if (StringsKt__StringsKt.z0(strP)) {
            return;
        }
        if (this.v.B("isSingleDefaultEmoticon") && this.v.B("defaultEmoticonsCount")) {
            return;
        }
        HM.e eVarC = yM.t.C().getDefaultEmoticonManager().c(strP);
        this.v.y0(eVarC.b());
        this.v.X(eVarC.a());
    }

    public int E() {
        return i0.a.g(this);
    }

    public final String E0(String message) {
        try {
            DataBaseResourceCrypto dataBaseResourceCryptoB = DataBaseResourceCrypto.a.b(getUserId(), this.v.h());
            if (message != null) {
                try {
                    return dataBaseResourceCryptoB.b(message);
                } catch (Exception unused) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    Intrinsics.i(String.format(Locale.US, "enc : %s, %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.v.h()), message}, 2)), "format(...)");
                }
            }
        } catch (Exception unused2) {
        }
        return message;
    }

    public final void E1() {
        D1();
        Kp.b bVar = Kp.b.a;
        if (C0989d.a(bVar).getUserId() > 0) {
            this.v.m0(C0989d.a(bVar).h(getUserId()));
        }
        F1();
    }

    public boolean F(i0 target) {
        Intrinsics.j(target, "target");
        if (!this.contentChanged) {
            return true;
        }
        this.contentChanged = false;
        return false;
    }

    public void F0() {
        if (L1()) {
            return;
        }
        Tp.a.a.b(new C1938i(33, this));
    }

    public String G0(boolean narrative, boolean maskSpoiler) {
        return maskSpoiler ? d1() : B();
    }

    public final boolean G1() {
        int i = b.a[v().ordinal()];
        if (i == 1) {
            Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            return ((h) this).x2();
        }
        if (i != 3) {
            return false;
        }
        Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
        return ((q) this).x2();
    }

    /* JADX INFO: renamed from: H0, reason: from getter */
    public String getAttachment() {
        return this.attachment;
    }

    public boolean H1() {
        JSONObject jSONObject = this._attachmentJson;
        if (jSONObject != null) {
            return jSONObject.optBoolean("kar", false);
        }
        return false;
    }

    public boolean I() {
        return !M1() && Op.b.j(this.scope);
    }

    /* JADX INFO: renamed from: I0, reason: from getter */
    public final hM.a getChatLogTag() {
        return this.chatLogTag;
    }

    public final boolean I1() {
        switch (b.a[v().ordinal()]) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                if (!Sz0.t.r(getMessage())) {
                }
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: J0, reason: from getter */
    public Op.a getChatRefererType() {
        return this.chatRefererType;
    }

    public boolean J1() {
        return false;
    }

    public String K0() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            return jSONObject != null ? jSONObject.has("csh") ? jSONObject.getString("csh") : jSONObject.has("cs") ? jSONObject.getString("cs") : "" : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public final boolean K1() {
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject == null) {
            return false;
        }
        try {
            if (jSONObject.has("safeBot")) {
                return jSONObject.getBoolean("safeBot");
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public final long getClientMessageId() {
        return this.clientMessageId;
    }

    public final boolean L1() {
        return getDeletedAt() > 0;
    }

    public String M0() {
        if (!ShareManager.P0(this) || this.chatMessageType == Op.c.Text || !this.mentions.isEmpty()) {
            return B();
        }
        String strH1 = getMessage();
        return strH1 == null ? "" : strH1;
    }

    public final boolean M1() {
        Long l = this.threadId;
        return (l != null ? l.longValue() : 0L) == 0;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public AiChatBotCommandAttachment getAiChatBotCommandAttachment() {
        return this.aiChatBotCommandAttachment;
    }

    public final String N0() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            return (jSONObject == null || !jSONObject.has("cmt")) ? "" : jSONObject.getString("cmt");
        } catch (Exception unused) {
            return "";
        }
    }

    public final boolean N1(boolean isClientTimeChanged) {
        int iIntValue;
        Integer numT = this.v.t();
        if (numT == null || (iIntValue = numT.intValue()) == -1) {
            return false;
        }
        return (((long) iIntValue) * 1000) - ((isClientTimeChanged ? HU.f.a.x1() : System.currentTimeMillis()) - (((long) this.createdAt) * 1000)) < 0;
    }

    public boolean O() {
        return this.v.b();
    }

    /* JADX INFO: renamed from: O0, reason: from getter */
    public final boolean getContentChanged() {
        return this.contentChanged;
    }

    public final boolean O1() {
        if (!HU.f.a.d3()) {
            return false;
        }
        int i = b.a[v().ordinal()];
        if (i == 1) {
            Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            h hVar = (h) this;
            return Rm.a.INSTANCE.g(hVar.C2(), hVar.H1());
        }
        if (i != 2) {
            return false;
        }
        a.Companion fVar = Rm.a.INSTANCE;
        Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.AlimtalkChatLog");
        return fVar.g(((C1899a) this).y2(), true);
    }

    public File P0() {
        String strQ0 = Q0();
        if (strQ0 == null || StringsKt__StringsKt.z0(strQ0)) {
            return null;
        }
        return com.kakao.talk.util.n.t(strQ0, String.valueOf(getChatRoomId()), getType());
    }

    /* JADX INFO: renamed from: P1, reason: from getter */
    public final boolean getIsHint() {
        return this.isHint;
    }

    public boolean Q() {
        if (this.chatMessageType != Op.c.Text) {
            return false;
        }
        if (E() > 500 || Sz0.t.f(getMessage(), "\n") >= 50) {
            return true;
        }
        JSONObject jSONObject = this._attachmentJson;
        if (jSONObject != null) {
            try {
                if (!jSONObject.has("path")) {
                    if (jSONObject.has("k")) {
                    }
                }
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public String Q0() {
        return h();
    }

    public boolean Q1(EnumC2843a chatRoomType) {
        c.Companion companion = Op.c.INSTANCE;
        return companion.e(getType()) || companion.g(getType());
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public boolean getMarkdown() {
        return this.markdown;
    }

    public String R0() {
        return INSTANCE.a(this._attachmentJson);
    }

    public final boolean R1() {
        int i = b.a[v().ordinal()];
        if (i == 1) {
            Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.LeverageChatLog");
            return ((h) this).B2();
        }
        if (i == 2) {
            Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.AlimtalkChatLog");
            return ((C1899a) this).x2();
        }
        if (i != 3) {
            return false;
        }
        Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.PlusLeverageChatLog");
        return ((q) this).y2();
    }

    public LocoCipherHelper.a S0() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null || !jSONObject.has("csk")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("csk");
            return new C0306c(jSONObject2.getString("sk"), jSONObject2.getLong("mid"), jSONObject2.getString("hash"));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean S1() {
        return this.v.s() > 0;
    }

    public long T0() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null) {
                return 0L;
            }
            if (jSONObject.has("sh")) {
                return jSONObject.getLong("sh");
            }
            if (jSONObject.has("s")) {
                return jSONObject.getLong("s");
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: T1, reason: from getter */
    public final boolean getIsNotDecoded() {
        return this.isNotDecoded;
    }

    public boolean U() {
        return k();
    }

    public final Uri U0() {
        File fileP0 = P0();
        if (fileP0 != null) {
            return Uri.fromFile(fileP0);
        }
        return null;
    }

    /* JADX INFO: renamed from: U1, reason: from getter */
    public final boolean getIsNotDecryptable() {
        return this.isNotDecryptable;
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    public long getDeletedAt() {
        return this.deletedAt;
    }

    public boolean V1() {
        return i0.a.f(this);
    }

    public final String W0(boolean narrative, boolean maskSpoiler) {
        String strK1 = k1();
        if (strK1 != null) {
            return strK1;
        }
        String string = getChatRefererType() == Op.a.KAKAOI ? App.I.a().getString(2132021167) : "";
        if (StringsKt__StringsKt.z0(string)) {
            return G0(narrative, maskSpoiler);
        }
        String str = string + ": " + G0(narrative, maskSpoiler);
        Intrinsics.i(str, "toString(...)");
        return str;
    }

    public final boolean W1() {
        return ((int) (System.currentTimeMillis() / ((long) 1000))) - getCreatedAt() > 86400;
    }

    public final boolean X1(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        return Z1(new Function0() { // from class: hs.c
            public final Object invoke() {
                return Boolean.valueOf(com.kakao.talk.db.model.chatlog.c.Y1(this.C));
            }
        }, chatRoom);
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public Long getThreadId() {
        return this.threadId;
    }

    public final Integer Y0() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null || !jSONObject.has("linkify")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("linkify");
            if (jSONObject2.has("count")) {
                return Integer.valueOf(jSONObject2.getInt("count"));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final Integer Z0() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null || !jSONObject.has("linkify")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("linkify");
            if (jSONObject2.has("eventId")) {
                return Integer.valueOf(jSONObject2.getInt("eventId"));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean Z1(Function0<Boolean> isValidScope, C2730t chatRoom) {
        return ((Boolean) isValidScope.invoke()).booleanValue() && !CollectionsKt.contains(CollectionsKt.listOf(new Op.c[]{Op.c.Mvoip, Op.c.VoxRoom}), this.chatMessageType) && (l.e.k.a(chatRoom, this) || (K1() && !p1.a.O(this.id)));
    }

    public final String a1() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null || !jSONObject.has("linkify")) {
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("linkify");
            if (jSONObject2.has("id")) {
                return jSONObject2.getString("id");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean a2(C2730t chatRoom) {
        Intrinsics.j(chatRoom, "chatRoom");
        return Z1(new Function0() { // from class: hs.b
            public final Object invoke() {
                return Boolean.valueOf(com.kakao.talk.db.model.chatlog.c.b2(this.C));
            }
        }, chatRoom);
    }

    public final int b1() {
        if (this.v.B("localThumbnailHeight")) {
            return this.v.o();
        }
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject != null) {
            return jSONObject.has("localThumbnailHeight") ? jSONObject.optInt("localThumbnailHeight", 0) : jSONObject.optInt("android_fth", 0);
        }
        return 0;
    }

    public final int c1() {
        if (this.v.B("localThumbnailWidth")) {
            return this.v.q();
        }
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject != null) {
            return jSONObject.has("localThumbnailWidth") ? jSONObject.optInt("localThumbnailWidth", 0) : jSONObject.optInt("android_ftw", 0);
        }
        return 0;
    }

    public final boolean c2() {
        JSONObject jSONObject = get_attachmentJson();
        return this.chatMessageType == Op.c.Universal && (jSONObject != null && jSONObject.has("TID") && jSONObject.has("P") && jSONObject.has("L"));
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public AllMention getAllMention() {
        return this.allMention;
    }

    public final String d1() {
        String strK1 = k1();
        if (strK1 != null) {
            return strK1;
        }
        C2730t c2730tD0 = C2603J0.INSTANCE.j().d0(this.chatRoomId);
        String strP = p();
        if (yM.t.D().getChatBubbleFacade().d(this)) {
            strP = yM.t.D().getChatBubbleFacade().c(strP, g()).toString();
        }
        if ((!g().isEmpty() || !getSpoilers().isEmpty()) && c2730tD0 != null) {
            strP = Ao.k.A(new ChatMessage(p(), g(), (List) null, (AiChatBotCommandAttachment.Shortcut) null, getAllMention(), getSpoilers(), 12, (DefaultConstructorMarker) null), false, O3.q(c2730tD0), c2730tD0, false, false, true, 16, null).toString();
        }
        return (!Q() || strP.length() <= 500) ? strP : Y0.t(strP, Bo.g.k(strP, y(), 500)).toString();
    }

    public final void d2(int type, String message) {
        try {
            DataBaseResourceCrypto dataBaseResourceCryptoA = DataBaseResourceCrypto.a.a(getUserId());
            String strH1 = getMessage();
            if (strH1 == null) {
                strH1 = "";
            }
            String strC = dataBaseResourceCryptoA.c(strH1);
            JSONObject jSONObjectK = this.v.k();
            jSONObjectK.put("previous_message", strC);
            jSONObjectK.put("previous_enc", dataBaseResourceCryptoA.d());
            this.v.B0(jSONObjectK.toString());
        } catch (Exception unused) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            Intrinsics.i(String.format(Locale.US, "enc : %s, %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.v.h()), message}, 2)), "format(...)");
        }
        if (getType() == Op.c.Reply.getValue()) {
            Intrinsics.h(this, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.ReplyChatLog");
            ((t) this).A2();
        }
        s2(type);
        l2(message);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public int getCreatedAt() {
        return this.createdAt;
    }

    public final Friend e1() {
        return f1(C2603J0.INSTANCE.j().d0(this.chatRoomId));
    }

    public boolean equals(Object other) {
        if (other instanceof c) {
            c cVar = (c) other;
            if (this.id == cVar.id && this.chatRoomId == cVar.chatRoomId && this.userId == cVar.userId) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.v.B("isMine") ? this.v.F() : C0989d.a(Kp.b.a).h(getUserId());
    }

    public final Friend f1(C2730t chatRoom) {
        ls.l lVarU0;
        ls.l lVarU02;
        if (chatRoom != null && C0800d.a.g(chatRoom, getChatRefererType(), this.userId)) {
            Friend friendO = O3.q(chatRoom) ? B1.a.o(this.userId, chatRoom.getLinkId()) : C.a.p(this.userId);
            return friendO == null ? Friend.INSTANCE.d(this.userId) : friendO;
        }
        if (O3.q(chatRoom)) {
            if (chatRoom == null || (lVarU02 = chatRoom.U0()) == null) {
                return null;
            }
            return ls.l.B(lVarU02, this.userId, chatRoom.getLinkId(), null, 4, null);
        }
        if (chatRoom == null || (lVarU0 = chatRoom.U0()) == null) {
            return null;
        }
        return ls.l.s(lVarU0, this.userId, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0106 A[Catch: JSONException -> 0x0108, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0108, blocks: (B:7:0x0020, B:9:0x0026, B:12:0x0030, B:15:0x003f, B:17:0x0045, B:18:0x0052, B:20:0x0058, B:22:0x005e, B:24:0x0068, B:25:0x0074, B:26:0x0076, B:28:0x007c, B:30:0x0082, B:31:0x0091, B:33:0x0097, B:35:0x009d, B:36:0x00b9, B:42:0x00d5, B:46:0x00dd, B:48:0x00e1, B:50:0x00e7, B:51:0x00e9, B:53:0x00ef, B:55:0x00f5, B:56:0x0102, B:41:0x00cb, B:57:0x0106, B:38:0x00bf), top: B:64:0x0020, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f2(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.c.f2(java.lang.String):void");
    }

    public List<Mention> g() {
        return this.mentions;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g1(kotlin.coroutines.Continuation<? super hM.a> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.kakao.talk.db.model.chatlog.c.d
            if (r0 == 0) goto L13
            r0 = r7
            com.kakao.talk.db.model.chatlog.c$d r0 = (com.kakao.talk.db.model.chatlog.c.d) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakao.talk.db.model.chatlog.c$d r0 = new com.kakao.talk.db.model.chatlog.c$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.D
            com.kakao.talk.db.model.chatlog.c r6 = (com.kakao.talk.db.model.chatlog.c) r6
            java.lang.Object r0 = r0.C
            com.kakao.talk.db.model.chatlog.c r0 = (com.kakao.talk.db.model.chatlog.c) r0
            kotlin.ResultKt.b(r7)
            goto L4e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.b(r7)
            dM.e r7 = dM.e.a
            long r4 = r6.id
            r0.C = r6
            r0.D = r6
            r0.G = r3
            java.lang.Object r7 = r7.q(r4, r0)
            if (r7 != r1) goto L4d
            return r1
        L4d:
            r0 = r6
        L4e:
            hM.a r7 = (hM.a) r7
            r6.chatLogTag = r7
            hM.a r6 = r0.chatLogTag
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.db.model.chatlog.c.g1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void g2(hM.a aVar) {
        this.chatLogTag = aVar;
    }

    public long getChatRoomId() {
        return this.chatRoomId;
    }

    public long getId() {
        return this.id;
    }

    public List<Spoiler> getSpoilers() {
        return this.markdown ? CollectionsKt.emptyList() : this.spoilers;
    }

    public long getUserId() {
        return this.userId;
    }

    public String h() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject != null) {
                if (jSONObject.has("urlh")) {
                    return jSONObject.getString("urlh");
                }
                if (jSONObject.has("url")) {
                    return jSONObject.getString("url");
                }
                if (jSONObject.has("path")) {
                    return jSONObject.getString("path");
                }
            }
            String strJ = j();
            if (StringsKt__StringsKt.z0(strJ)) {
                return null;
            }
            return "relay://" + strJ + ".content";
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h1 */
    public String getMessage() {
        String str;
        return (this.isNotDecoded || (str = this.message) == null) ? "" : str;
    }

    public void h2(Op.a aVar) {
        Intrinsics.j(aVar, "<set-?>");
        this.chatRefererType = aVar;
    }

    public int hashCode() {
        long j = this.id;
        int i = (527 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.chatRoomId;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String i1() {
        return "";
    }

    public final void i2(long chatRoomId) {
        this.chatRoomId = chatRoomId;
    }

    public String j() {
        return INSTANCE.b(this._attachmentJson);
    }

    public final int j1() {
        return Op.c.INSTANCE.c(getType());
    }

    public final void j2(boolean z) {
        this.contentChanged = z;
    }

    public boolean k() {
        return !StringsKt__StringsKt.z0(N0());
    }

    public final String k1() {
        Companion companion = INSTANCE;
        if (companion.d(this)) {
            return O() ? T1.q().toString() : T1.o().toString();
        }
        if (companion.f(this)) {
            return T1.a.M(this);
        }
        return null;
    }

    public void k2(long j) {
        this.deletedAt = j;
    }

    /* JADX INFO: renamed from: l1, reason: from getter */
    public long getPrevId() {
        return this.prevId;
    }

    public void l2(String str) {
        this.message = (str == null || !A1() || str.length() <= 3999) ? str != null ? iy0.s.S(str, "\u202e", "", false, 4, (Object) null) : null : iy0.s.S(Y0.t(str, 3999).toString(), "\u202e", "", false, 4, (Object) null);
    }

    /* JADX INFO: renamed from: m1, reason: from getter */
    public int getReferer() {
        return this.referer;
    }

    public final void m2(boolean z) {
        this.isNotDecryptable = z;
    }

    public int n() {
        return this.v.s();
    }

    /* JADX INFO: renamed from: n1, reason: from getter */
    public final int getScope() {
        return this.scope;
    }

    public void n2(long j) {
        this.prevId = j;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public EmojiAttachment getEmojiAttachment() {
        return this.emojiAttachment;
    }

    public final RP.c o1() {
        return (RP.c) this.scrapManager.getValue();
    }

    public void o2(int i) {
        this.referer = i;
    }

    public String p() {
        String strH1 = getMessage();
        return strH1 == null ? "" : strH1;
    }

    public String p1() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null || !jSONObject.has("path2")) {
                return null;
            }
            return jSONObject.getString("path2");
        } catch (Exception unused) {
            return null;
        }
    }

    public final void p2(int i) {
        this.scope = i;
    }

    public final String q1() {
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null || !jSONObject.has("scon")) {
                return null;
            }
            return jSONObject.getString("scon");
        } catch (Exception unused) {
            return null;
        }
    }

    public final void q2(String str) {
        this.supplement = str;
    }

    public String r() {
        return B();
    }

    /* JADX INFO: renamed from: r1, reason: from getter */
    public final String getSupplement() {
        return this.supplement;
    }

    public final void r2(Long l) {
        this.threadId = l;
    }

    public boolean s() {
        return i0.a.c(this);
    }

    public final Long s1() {
        return this.threadId;
    }

    public void s2(int i) {
        this.type = i;
        this.chatMessageType = Op.c.INSTANCE.b(i);
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public JSONObject get_attachmentJson() {
        return this._attachmentJson;
    }

    public File t1() {
        String strU1 = u1();
        if (strU1 == null || StringsKt__StringsKt.z0(strU1)) {
            return null;
        }
        return com.kakao.talk.util.n.t(strU1, String.valueOf(getChatRoomId()), getType());
    }

    public final void t2(JSONObject attachment) {
        ScrapMessagePreviewResponse scrapMessagePreviewResponseC;
        try {
            if (!attachment.has("universalScrapData") || attachment.isNull("universalScrapData")) {
                scrapMessagePreviewResponseC = null;
            } else {
                String string = attachment.getString("universalScrapData");
                Intrinsics.i(string, "getString(...)");
                scrapMessagePreviewResponseC = Ao.k.C(string);
            }
            this.universalScrapData = scrapMessagePreviewResponseC;
        } catch (Exception unused) {
            attachment.remove("universalScrapData");
        }
    }

    public String toString() {
        Intrinsics.h(this, "null cannot be cast to non-null type kotlin.Any");
        return "[class:" + getClass() + "] ChatLog [id=" + this.id + ", type=" + getType() + ", chatRoomId=" + this.chatRoomId + ", userId=" + this.userId + ", message=" + getMessage() + ", attachment=" + getAttachment() + ", createdAt=" + this.createdAt + ", v=" + this.v;
    }

    public String u1() {
        return v1();
    }

    public final void u2(long userId) {
        this.userId = userId;
    }

    public Op.c v() {
        Op.c cVar = this.chatMessageType;
        return cVar == null ? Op.c.UNDEFINED : cVar;
    }

    public String v1() {
        String strH;
        try {
            JSONObject jSONObject = this._attachmentJson;
            if (jSONObject == null) {
                return null;
            }
            if (jSONObject.has("thumbnailUrl")) {
                return jSONObject.getString("thumbnailUrl");
            }
            if (getType() == Op.c.Video.getValue() && (strH = h()) != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                String str = String.format(Locale.US, "%s.thumbnail", Arrays.copyOf(new Object[]{strH}, 1));
                Intrinsics.i(str, "format(...)");
                return str;
            }
            String strJ = j();
            if (StringsKt__StringsKt.z0(strJ)) {
                return null;
            }
            return "relay://" + strJ + ".thumbnail";
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: w1, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: x1, reason: from getter */
    public final ScrapMessagePreviewResponse getUniversalScrapData() {
        return this.universalScrapData;
    }

    public List<EmojiInfo> y() {
        return this.emojiAttachment.c();
    }

    public final void y0() {
        JSONObject jSONObject = get_attachmentJson();
        if (jSONObject == null) {
            try {
                String attachment = getAttachment();
                if (attachment == null) {
                    attachment = "{}";
                }
                jSONObject = new JSONObject(attachment);
            } catch (Exception unused) {
                getAttachment();
                return;
            }
        }
        jSONObject.put("safeBot", true);
        f2(jSONObject.toString());
    }

    public final UniversalViewData y1() {
        sn.b bVar = sn.b.a;
        ScrapMessagePreviewResponse scrapMessagePreviewResponse = this.universalScrapData;
        return bVar.g(scrapMessagePreviewResponse != null ? scrapMessagePreviewResponse.h() : null);
    }

    public final void z0(int type, String message) {
        String string;
        if (message != null) {
            try {
                JSONObject jSONObject = new JSONObject(message);
                if (jSONObject.has("hidden")) {
                    jSONObject.remove("hidden");
                }
                string = jSONObject.toString();
            } catch (JSONException unused) {
                this.v.h();
                string = null;
            }
        } else {
            string = null;
        }
        s2(type);
        if (string != null) {
            message = string;
        }
        l2(message);
    }

    public final JSONObject z1() {
        return this._attachmentJson;
    }

    public void F1() {
    }

    public void x0() {
    }
}
