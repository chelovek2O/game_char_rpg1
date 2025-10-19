(ns game.main
  (:require [game.core :as core]
            [game.entities :as entities]
            [game.items :as items]
            [game.battle :as battle]))

;; Пример использования системы
(defn -main
  "Демонстрация работы системы"
  [& args]
  
  ;; Создаем персонажей
  (let [warrior (-> (core/create-character :health 120 :mana 20 :strength 15)
                   (entities/add-to-inventory :health-potion)
                   (entities/add-to-inventory :strength-potion))
        
        mage (-> (core/create-character :health 80 :mana 100 :strength 5)
                (entities/add-to-inventory :mana-potion)
                (entities/add-to-inventory :super-potion))
        
        rogue (-> (core/create-character :health 100 :mana 40 :strength 12)
                 (entities/add-to-inventory :health-potion))
        
        ;; враги
        goblin (core/create-character :health 50 :mana 0 :strength 8)
        orc (core/create-character :health 80 :mana 0 :strength 12)
        
        ;; отряды
        party [warrior mage rogue]
        enemies [goblin orc]
        
        ;; битва
        battle-state (battle/create-battle-state party enemies)
        
        
        turns (take 3 (battle/next-turn battle-state))]
    
    (println "=== RPG CHARACTER MANAGEMENT SYSTEM 10000===")
    (println "\n ПЕРСОНАЖИ:")
    (doseq [char party]
      (println "  " char))
    
    (println "\n ПРЕДМЕТЫ:")
    (doseq [[key item] items/items]
      (println "  " (:name item) "-" (:description item)))
    
    (println "\n ХОДЫ БИТВЫ:")
    (doseq [turn turns]
      (println "\n  Ход" (:turn turn))
      (println "  Действия:" (map :action (:actions turn)))
      (println "  Сводка:" (battle/battle-summary turn)))
    
    
    (println "\n✨ ДЕМОНСТРАЦИЯ ЭФФЕКТОВ:")
    (let [test-char (core/create-character)
          effects [items/health-potion-effect
                  items/strength-potion-effect]
          char-with-effects (items/apply-effects test-char effects)]
      (println "  До эффектов:" test-char)
      (println "  После эффектов:" char-with-effects))
    
    (println "\n🎉 СИСТЕМА РАБОТАЕТ!")))


(comment
  (-main))