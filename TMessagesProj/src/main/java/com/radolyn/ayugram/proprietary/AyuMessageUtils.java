package com.radolyn.ayugram.proprietary;

import android.text.TextUtils;

import com.radolyn.ayugram.database.entities.AyuMessageBase;
import com.radolyn.ayugram.database.entities.EditedMessage;
import com.radolyn.ayugram.messages.AyuSavePreferences;

import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;

public final class AyuMessageUtils {
    private AyuMessageUtils() {
    }

    public static void map(AyuSavePreferences prefs, AyuMessageBase out) {
        if (prefs == null || out == null) {
            return;
        }

        TLRPC.Message message = prefs.getMessage();
        out.userId = prefs.getUserId();
        out.dialogId = prefs.getDialogId();
        out.topicId = prefs.getTopicId();
        out.messageId = prefs.getMessageId();

        if (message == null) {
            return;
        }

        out.groupedId = message.grouped_id;
        out.date = message.date;
        out.flags = message.flags;
        out.editDate = message.edit_date;
        out.views = message.views;
        out.text = message.message;
        out.entityCreateDate = prefs.getRequestCatchTime();

        if (message.from_id != null) {
            out.fromId = MessageObject.getPeerId(message.from_id);
        }
        if (message.peer_id != null) {
            out.peerId = MessageObject.getPeerId(message.peer_id);
        }
        if (message.fwd_from != null) {
            out.fwdFlags = message.fwd_from.flags;
            out.fwdDate = message.fwd_from.date;
            out.fwdName = message.fwd_from.from_name;
            out.fwdPostAuthor = message.fwd_from.post_author;
            if (message.fwd_from.from_id != null) {
                out.fwdFromId = MessageObject.getPeerId(message.fwd_from.from_id);
            }
        }
        if (message.reply_to != null) {
            out.replyFlags = message.reply_to.flags;
            out.replyMessageId = message.reply_to.reply_to_msg_id;
            out.replyTopId = message.reply_to.reply_to_top_id;
            out.replyForumTopic = message.reply_to.forum_topic;
            if (message.reply_to.reply_to_peer_id != null) {
                out.replyPeerId = MessageObject.getPeerId(message.reply_to.reply_to_peer_id);
            }
        }
    }

    public static void mapMedia(AyuSavePreferences prefs, AyuMessageBase out, boolean includeMediaPath) {
        if (prefs == null || out == null) {
            return;
        }

        TLRPC.Message message = prefs.getMessage();
        if (message == null || message.media == null) {
            return;
        }

        if (includeMediaPath) {
            out.mediaPath = null;
        }
        out.mimeType = message.media.document != null ? message.media.document.mime_type : null;
    }

    public static void map(EditedMessage source, TLRPC.Message out, int currentAccount) {
        if (source == null || out == null) {
            return;
        }

        out.id = source.messageId;
        out.date = source.date;
        out.edit_date = source.editDate;
        out.message = TextUtils.isEmpty(source.text) ? "" : source.text;
        out.dialog_id = source.dialogId;
        out.grouped_id = source.groupedId;

        if (source.fromId != 0) {
            out.from_id = new TLRPC.TL_peerUser();
            out.from_id.user_id = source.fromId;
        }

        if (source.peerId != 0) {
            TLRPC.Peer peer = new TLRPC.TL_peerUser();
            peer.user_id = source.peerId;
            if (source.peerId < 0) {
                peer = new TLRPC.TL_peerChat();
                peer.chat_id = -source.peerId;
            }
            out.peer_id = peer;
        }
    }

    public static void mapMedia(EditedMessage source, TLRPC.Message out) {
        if (source == null || out == null || TextUtils.isEmpty(source.mimeType)) {
            return;
        }

        out.media = new TLRPC.TL_messageMediaDocument();
        out.media.document = new TLRPC.TL_document();
        out.media.document.mime_type = source.mimeType;
    }
}
