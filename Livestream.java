package org.example.viewcheck;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Livestream {

    public long user_id;
    public String user_name;
    public int user_avatar_id;
    public String avatar_link;

    public long event_id;
    public String event_title;
    public String event_file;

    public String category_name;
    public int viewers_count;

    public String social_media;
    public String social_username;
    public String discord_discriminator;

    public String channel_arn;
    public String playback_url;
    public String original_playback_url;
    public String dvr_url;

    @Override
    public String toString() {
        return String.format(
                "%s (%d viewers, id: %s) — %s",
                user_name,
                viewers_count,
                user_id,
                playback_url
        );
    }

    public String streamKey() {
        return user_id + ":" + event_id;
    }

}
