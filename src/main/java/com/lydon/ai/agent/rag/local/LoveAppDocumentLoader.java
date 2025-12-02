package com.lydon.ai.agent.rag.local;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.markdown.MarkdownDocumentReader;
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
@Slf4j
public class LoveAppDocumentLoader {
    ResourcePatternResolver resourcePatternResolver;
   LoveAppDocumentLoader(ResourcePatternResolver resourcePatternResolver){
       log.info("LoveAppDocumentLoader init");
       this.resourcePatternResolver=resourcePatternResolver;
   }

   public List<Document> loadMarkDownDocuments(){
       List<Document> list=new ArrayList<>();
//       List<Document> finalList = new ArrayList<>();
       try {
//           Resource[] resources=resourcePatternResolver.getResources("classpath:document/*/*.md");
           Resource[] resources=resourcePatternResolver.getResources("classpath:document/loveObj/*.md");
           for (Resource resource : resources) {
               String fileName=resource.getFilename();
               MarkdownDocumentReaderConfig config = MarkdownDocumentReaderConfig.builder()
                       .withHorizontalRuleCreateDocument(true)
                       .withIncludeCodeBlock(false)
                       .withIncludeBlockquote(false)
                       .withAdditionalMetadata("filename", fileName)
                       .build();

               MarkdownDocumentReader reader = new MarkdownDocumentReader(resource, config);
               list.addAll(reader.get());
           }

           // 应用文本切分
//           TextSplitter splitter = new TokenTextSplitter(true);
//           finalList = splitter.apply(list);
       } catch (IOException e) {
           throw new RuntimeException(e);
       }

       return list;
   }

}
