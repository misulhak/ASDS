package com.asds.story;

import com.asds.story.dto.AiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.image.ImageModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
// Cloudinary 서비스 임포트 (패키지 경로는 프로젝트에 맞게 확인해 주세요)
// import com.asds.common.service.CloudinaryService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class StoryAiService {

    private final OpenAiClient openAiClient;
    private final ImageModel imageModel;
    private final ObjectMapper objectMapper;
    // private final CloudinaryService cloudinaryService; // [주석 해제 필요] Cloudinary 연동 시 추가

    public AiResponse generateFirstPage(String name, String personality) {
        String userPrompt = String.format(
                "주인공 이름은 '%s'이고, 성격은 '%s'이야. 이 설정으로 동화의 시작 장면을 만들어줘.",
                name, personality
        );

        String task = "제목(title), 내용(pageContent), 주인공 묘사(characterDesc), 선택지 2개(options), 이미지 프롬프트(imagePrompt)를 포함해줘.";

        return callAiAndParse(userPrompt, task);
    }

    public AiResponse generateNextScene(String characterDesc, String userSelection) {
        String userPrompt = String.format(
                "주인공 특징: %s. 아이의 선택: '%s'.",
                characterDesc, userSelection
        );

        String task = "다음 장면 내용(pageContent)과 선택지 2개(options)를 만들어줘.";

        return callAiAndParse(userPrompt, task);
    }

    private AiResponse callAiAndParse(String userPrompt, String task) {
        String systemPrompt = """
                너는 아동용 동화 작가야. 반드시 JSON으로만 응답해.
                JSON 포맷:
                {
                  "title": "...",
                  "pageContent": "...",
                  "characterDesc": "...",
                  "options": ["...", "..."],
                  "imagePrompt": "..."
                }
                """;

        try {
            List<ChatMessage> messages = List.of(
                    SystemMessage.from(systemPrompt),
                    UserMessage.from(userPrompt + " " + task)
            );

            log.info("AI 텍스트 호출 시작...");
            String jsonResponse = openAiClient.chat(messages);
            log.info("AI 텍스트 수신 성공!");

            String cleanedJson = jsonResponse.substring(jsonResponse.indexOf("{"), jsonResponse.lastIndexOf("}") + 1);
            return objectMapper.readValue(cleanedJson, AiResponse.class);
        } catch (Exception e) {
            log.error("에러 발생: ", e);
            throw new RuntimeException("AI 처리 중 에러가 났어요: " + e.getMessage());
        }
    }

    /**
     * [수정] DALL-E 3로 그림을 그리고 Cloudinary URL을 반환합니다.
     */
    public String generateIllustration(String imagePrompt) {
        try {
            log.info("DALL-E 3 삽화 생성 요청 프롬프트: {}", imagePrompt);

            // 1. DALL-E 3를 통해 이미지 생성 (임시 URL 반환됨)
            String tempUrl = imageModel.generate(imagePrompt).content().url().toString();
            log.info("DALL-E 3 생성 성공 (임시 URL): {}", tempUrl);

            // 2. [중요] 임시 URL은 1시간 뒤 만료되므로 Cloudinary에 업로드합니다.
            // 아직 CloudinaryService가 준비 안 됐다면 우선 tempUrl을 리턴해서 테스트하세요!
            // String finalUrl = cloudinaryService.uploadFromUrl(tempUrl);
            // return finalUrl;

            return tempUrl; // 임시 테스트용 (나중에 위 주석을 해제하세요!)

        } catch (Exception e) {
            log.error("이미지 생성 실패: ", e);
            return null; // 실패 시 null 반환 (또는 기본 이미지 URL)
        }
    }
}