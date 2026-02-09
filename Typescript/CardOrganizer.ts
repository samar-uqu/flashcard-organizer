import { flashCard } from "./flashCard";

export interface CardOrganizer{
    stableSort(cards:flashCard[]):flashCard[];
}